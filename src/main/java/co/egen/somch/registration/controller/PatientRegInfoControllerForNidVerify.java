package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.config.app_config.AppConfiguration;
import co.egen.somch.registration.external_api.nid_verify.*;
import co.egen.somch.registration.service.validator.PatientRegInfoValidatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.regex.Pattern;

@RestController
@RequestMapping(path = "/patient-reg-info-for-nid-verify")
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoControllerForNidVerify extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final RestTemplate restTemplate;
  private final PatientRegInfoValidatorService patientRegInfoValidatorService;
  public String dghsAccessToken;
  public LocalDateTime dghsAccessTokenAt;
  private final AppConfiguration appConfiguration;

  @PostMapping()
  public ResponseEntity<ApiResponse<NidResponseForEmployeeAndPatient>> patientRegInfoForNidVerify(
    @RequestBody NidOrBrnInfoRequest nidOrBrnInfoRequest) {

    if (Objects.isNull(nidOrBrnInfoRequest.getType())) {
      throw new UserInformException("type can not be null");
    }
    if (!(Objects.equals(nidOrBrnInfoRequest.getType(), "nid")
      || Objects.equals(nidOrBrnInfoRequest.getType(), "brn"))) {
      throw new UserInformException("type must be brn or nid");
    }
    if (Objects.isNull(nidOrBrnInfoRequest.getDob())) {
      throw new UserInformException("Have to send Date of birth");
    }

    if (!Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$").matcher(nidOrBrnInfoRequest.getDob()).matches()) {
      throw new UserInformException("Date of birth must be YYYY-MM-DD format");
    }
    if (Objects.equals(nidOrBrnInfoRequest.getType(), "nid")) {
      if (!(Pattern.compile("^([0-9]{10})$|^([(0-9)]{13})$|^([(0-9)]{17})$").matcher(nidOrBrnInfoRequest.getNidOrBrn()).matches())) {
        throw new UserInformException("Nid must 10 or 13 or 17 digit");
      }
    }
    if (Objects.equals(nidOrBrnInfoRequest.getType(), "brn")) {
      if (!(Pattern.compile("^([0-9]{17})$").matcher(nidOrBrnInfoRequest.getNidOrBrn()).matches())) {
        throw new UserInformException("Brn must 17 digit");
      }
    }
    this.patientRegInfoValidatorService.isNidOrBrnValidOnSave(nidOrBrnInfoRequest);

    if (!appConfiguration.getDghsNidValidateFlag()) {
      System.out.println("DGHS Nid validation is turn off");
      throw new UserInformException("Could not verify Nid/Brn");
    }else{
      System.out.println("DGHS Nid validation is turn on");
    }

    if (Objects.isNull(dghsAccessToken) || ((Objects.nonNull(dghsAccessTokenAt) && dghsAccessTokenAt.until(LocalDateTime.now(), ChronoUnit.SECONDS) > 5 * 60))) {
      HttpHeaders headers2 = new HttpHeaders();
      headers2.add("client-id", appConfiguration.getDghsNidClientId());
      headers2.add("X-Auth-Token", appConfiguration.getDghsNidXAuthToken());

      NidCredentialDto patientNidVerifyDto2 = new NidCredentialDto();
      patientNidVerifyDto2.setEmail(appConfiguration.getDghsNidEmail());
      patientNidVerifyDto2.setPassword(appConfiguration.getDghsNidPassword());
      HttpEntity<NidCredentialDto> entity2 = new HttpEntity<>(patientNidVerifyDto2, headers2);
      ResponseEntity<NidCredentialDto> response2;
      try {
        response2 = restTemplate
          .exchange(appConfiguration.getDghsNidAuthLink(), HttpMethod.POST, entity2, NidCredentialDto.class);
        this.dghsAccessToken = response2.getBody().getAccess_token();
        this.dghsAccessTokenAt = LocalDateTime.now();
      } catch (RuntimeException re) {
        dghsAccessToken = null;
        re.printStackTrace();
        throw new UserInformException("Could not verify Nid/Brn");
      }
    } else {
      System.out.println("Not calling DGHS Auth API, because auth id is still valid");
    }
    if (Objects.isNull(dghsAccessToken)) {
      throw new UserInformException("Could not verify Nid/Brn");
    }

    HttpHeaders headers3 = new HttpHeaders();
    headers3.add("Content-Type", "application/json");
    headers3.add("email", appConfiguration.getDghsNidEmail());
    headers3.add("X-Auth-Token", this.dghsAccessToken);
    headers3.add("client-id", appConfiguration.getDghsNidClientId());

    NidRequest nidRequest = new NidRequest();
    nidRequest.setPerformer(appConfiguration.getDghsNidPerformer());
    nidRequest.setNidOrBrn(nidOrBrnInfoRequest.getNidOrBrn());
    nidRequest.setType(nidOrBrnInfoRequest.getType());
    nidRequest.setName("name");
    nidRequest.setDob(nidOrBrnInfoRequest.getDob());
    HttpEntity<NidRequest> entity3 = new HttpEntity<>(nidRequest, headers3);

    try {
      ResponseEntity<NidResponse> response3 = restTemplate
        .exchange(appConfiguration.getDghsNidPatientDataLink(), HttpMethod.POST, entity3, NidResponse.class);
      System.out.println(response3.getStatusCode());
      System.out.println(response3.getBody().getCitizenData().getFullName_English());
      if (response3.getStatusCodeValue() == 200) {
        NidResponseForEmployeeAndPatient response4 = new NidResponseForEmployeeAndPatient();
        response4.setVerifyToken(response3.getBody().getVerifyToken());
        response4.setMobile(response3.getBody().getCitizenData().getMobile());

        if (Objects.nonNull(response3.getBody().getCitizenData().getFullName_English()) &&
          !response3.getBody().getCitizenData().getFullName_English().equals("")) {
          response4.setPatientNameFromNidBrn(response3.getBody().getCitizenData().getFullName_English());
        } else {
          response4.setPatientNameFromNidBrn(response3.getBody().getCitizenData().getFullName_Bangla());
        }
        response4.setFullNameBanglaFromNidBrn(response3.getBody().getCitizenData().getFullName_Bangla());
        response4.setFullNameEnglishFromNidBrn(response3.getBody().getCitizenData().getFullName_English());

        response4.setBinBrnFromNidBrn(response3.getBody().getCitizenData().getBin_BRN());
        response4.setCitizenNidFromNidBrn(response3.getBody().getCitizenData().getCitizen_nid());
        response4.setDob(response3.getBody().getCitizenData().getDob());
        response4.setGenderCode(response3.getBody().getCitizenData().getGender());

        response4.setMotherNameBanglaFromNidBrn(response3.getBody().getCitizenData().getMotherName_Bangla());
        response4.setMotherNameEnglishFromNidBrn(response3.getBody().getCitizenData().getMotherName_English());
        response4.setFatherNameBanglaFromNidBrn(response3.getBody().getCitizenData().getFatherName_Bangla());
        response4.setFatherNameEnglishFromNidBrn(response3.getBody().getCitizenData().getFatherName_English());

        return responseFactory.saveResponse("Nid/Brn verified", response4);
      } else {
        System.out.println("Nid/Brn NOT verified 1");
        throw new UserInformException("Nid/Brn with Date of Birth is NOT verified");
      }
    } catch (HttpClientErrorException.NotFound nf) {
      nf.printStackTrace();
      System.out.println("Nid/Brn NOT verified 2");
      throw new UserInformException("Nid/Brn with Date of Birth is NOT verified");
    } catch (RuntimeException re) {
      re.printStackTrace();
      System.out.println("Nid/Brn NOT verified 3");
      throw new UserInformException("Could not verify Nid/Brn");
    }
  }

}
