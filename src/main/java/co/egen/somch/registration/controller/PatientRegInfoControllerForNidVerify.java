package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.external_api.nid_verify.NidCredentialDto;
import co.egen.somch.registration.external_api.nid_verify.NidOrBrnInfoRequest;
import co.egen.somch.registration.external_api.nid_verify.NidRequest;
import co.egen.somch.registration.external_api.nid_verify.NidResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping(path = "/patient-reg-info-for-nid-verify")
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoControllerForNidVerify extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final RestTemplate restTemplate;
  public String dghsAccessToken;

  @PostMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> patientRegInfoForNidVerify(
    @RequestBody NidOrBrnInfoRequest nidOrBrnInfoRequest) {

    HttpHeaders headers2 = new HttpHeaders();
    headers2.add("client-id", "187073");
    headers2.add("X-Auth-Token", "447f4fafeabe538f914d82f21b4c4a6c685e99504c7ba6f897c1f0411383d9fe");

    NidCredentialDto patientNidVerifyDto2 = new NidCredentialDto();
    patientNidVerifyDto2.setEmail("magosmanimedhos@gmail.com");
    patientNidVerifyDto2.setPassword("0$Ma!n^@231");
    HttpEntity<NidCredentialDto> entity2 = new HttpEntity<>(patientNidVerifyDto2, headers2);

    ResponseEntity<NidCredentialDto> response2 = restTemplate
      .exchange("https://hris-training.mohfw.gov.bd/api/1.0/sso/signin", HttpMethod.POST, entity2, NidCredentialDto.class);

    System.out.println(response2.getStatusCode());
    System.out.println(response2.getBody().getAccess_token());
    this.dghsAccessToken = response2.getBody().getAccess_token();

    HttpHeaders headers3 = new HttpHeaders();
    headers3.add("Content-Type", "application/json");
    headers3.add("email", "magosmanimedhos@gmail.com");
    headers3.add("X-Auth-Token", this.dghsAccessToken);
    headers3.add("client-id", "187073");

    NidRequest nidRequest = new NidRequest();
    nidRequest.setPerformer("0f3ea8ea-a38a-433f-8cdc-c4d77efa04a8");
    nidRequest.setNidOrBrn(nidOrBrnInfoRequest.getNidOrBrn());
    nidRequest.setType(nidOrBrnInfoRequest.getType());
    nidRequest.setName("name");
    nidRequest.setDob(nidOrBrnInfoRequest.getDob());
    HttpEntity<NidRequest> entity3 = new HttpEntity<>(nidRequest, headers3);

    ResponseEntity<NidResponse> response3 = restTemplate
      .exchange("https://proxy.mcishr.dghs.gov.bd/verify-and-get-data", HttpMethod.POST, entity3, NidResponse.class);

    System.out.println(response3.getStatusCode());
    System.out.println(response3.getBody().getCitizenData().getFullName_English());

    return responseFactory.saveResponse("nid_verify verified", null);
  }

}
