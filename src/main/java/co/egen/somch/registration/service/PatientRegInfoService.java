package co.egen.somch.registration.service;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.dto.registration_service.PatientRegDocDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.file_service.FileCategoryEnum;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.registration.config.app_config.AppConfiguration;
import co.egen.somch.registration.controller.request_dto.PatientRegInfoReportDto;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.controller.request_dto.PatientRelationshipRequestDto;
import co.egen.somch.registration.controller.request_dto.PrivilegeStatusRequest;
import co.egen.somch.registration.dto.report.EmergencyPatientRegInfoReportDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.ReportResourceEnum;
import co.egen.somch.registration.external_api.nid_verify.*;
import co.egen.somch.registration.proxy.file_service.FileService;
import co.egen.somch.registration.repository.PatientRegDocRepository;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.common.ReportResourceService;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import co.egen.somch.registration.service.query.PatientRegInfoQueryService;
import co.egen.somch.registration.service.transform.PatientRegDocTransformService;
import co.egen.somch.registration.service.transform.PatientRegInfoTransformService;
import co.egen.somch.registration.service.validator.PatientRegInfoValidatorService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.registration.service.transform.PatientRegInfoTransformService.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoService {

  private final EntityManager entityManager;
  private final PatientRegInfoRepository patientRegInfoRepository;
  private final PatientRegDocRepository patientRegDocRepository;
  private final EntityValidationService entityValidationService;
  private final FileService fileService;
  private final ReportResourceService reportResourceService;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final CurrentPatientAccountProvider currentPatientAccountProvider;
  private final PatientRegInfoQueryService patientRegInfoQueryService;
  private final PatientRegInfoValidatorService patientRegInfoValidatorService;
  private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;
  private final RestTemplate restTemplate;
  private final AppConfiguration appConfiguration;
  public String dghsAccessToken;
  public LocalDateTime dghsAccessTokenAt;

  @org.springframework.transaction.annotation.Transactional
  public PatientRegInfoDto savePatientRegInfoByEmployee(PatientRegInfoDto patientRegInfoDto) {
    this.patientRegInfoValidatorService.patientRegInfoValidationOnSaveByEmployee(patientRegInfoDto);
    synchronized (this) {
      patientRegInfoDto.setEnabled(true);
      patientRegInfoDto.getPatientRegInfoBasicDto().setPatientRegId(this.patientRegIdGenerator());
      patientRegInfoDto.getPatientRegInfoBasicDto().setRegistrationDate(LocalDateTime.now());
      PatientRegInfo patientRegInfo = mapPatientRegInfo(new PatientRegInfo(), patientRegInfoDto);
      System.out.println("DghsHealthId " + patientRegInfoDto.getDghsHealthId() +
        "NidVerified " + patientRegInfoDto.getNidVerified() +
        "BrnVerified " + patientRegInfoDto.getBrnVerified());
      if (StringUtils.isEmpty(patientRegInfoDto.getDghsHealthId())
        && (Objects.equals(patientRegInfoDto.getNidVerified(),true) || Objects.equals(patientRegInfoDto.getBrnVerified(),true))) {
        patientRegInfo.setDghsHealthId(this.getDghsHealthId(patientRegInfoDto));
      }

      PatientRegInfo savedPatientRegInfo = patientRegInfoRepository.save(patientRegInfo);
      List<PatientRegDocDto> patientRegDocDtoList = new ArrayList<>();
      if (!CollectionUtils.isEmpty(patientRegInfoDto.getPatientRegDocDtoList())) {
        for (PatientRegDocDto patientRegDocDto : patientRegInfoDto.getPatientRegDocDtoList()) {
          PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
          patientRegDoc.setPatientRegInfo(savedPatientRegInfo);
          PatientRegDoc savedPatientRegDoc = patientRegDocRepository.save(patientRegDoc);
          PatientRegDocDto patientRegDocDto1 = PatientRegDocTransformService.mapPatientRegDocDto(savedPatientRegDoc, new PatientRegDocDto());
          patientRegDocDtoList.add(patientRegDocDto1);
        }
      }
      var t = PatientRegInfoTransformService.mapPatientRegInfoDto(savedPatientRegInfo, new PatientRegInfoDto());
      t.setPatientRegDocDtoList(patientRegDocDtoList);
      return t;
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public PatientRegInfoDto savePatientRegInfoByPatientAccount(PatientRegInfoDto patientRegInfoDto) {
    this.patientRegInfoValidatorService.patientRegInfoValidationOnSaveByPatient(patientRegInfoDto);
    if (Objects.equals(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey(), PatientRelationTypeEnum.SELF)
      && checkSelfPatientRelationTypeExist(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())) {
      throw new UserInformException("Can not have more than one self");
    }
    synchronized (this) {
      patientRegInfoDto.setEnabled(true);
      patientRegInfoDto.getPatientRegInfoBasicDto().setPatientRegId(this.patientRegIdGenerator());
      patientRegInfoDto.getPatientRegInfoBasicDto().setRegistrationDate(LocalDateTime.now());
      PatientRegInfo patientRegInfo = mapPatientRegInfoByPatient(new PatientRegInfo(), patientRegInfoDto);
      if (Objects.nonNull(currentPatientAccountProvider.getCurrentPatientAccount()) &&
        Objects.nonNull(currentPatientAccountProvider.getCurrentPatientAccount().getId())) {
        patientRegInfo.setPatientAccount(new PatientAccount(currentPatientAccountProvider.getCurrentPatientAccount().getId()));
      }
      patientRegInfo.setPrivilegedPatientApproved(false);
      patientRegInfo.setApproveReason(null);
      patientRegInfo.setRejectReason(null);

      System.out.println("DghsHealthId " + patientRegInfoDto.getDghsHealthId() +
        "NidVerified " + patientRegInfoDto.getNidVerified() +
        "BrnVerified " + patientRegInfoDto.getBrnVerified());
      if (StringUtils.isEmpty(patientRegInfoDto.getDghsHealthId())
        && (Objects.equals(patientRegInfoDto.getNidVerified(),true) || Objects.equals(patientRegInfoDto.getBrnVerified(),true))) {
        patientRegInfo.setDghsHealthId(this.getDghsHealthId(patientRegInfoDto));
      }

      PatientRegInfo savedPatientRegInfo = patientRegInfoRepository.save(patientRegInfo);
      List<PatientRegDocDto> patientRegDocDtoList = new ArrayList<>();
      if (!CollectionUtils.isEmpty(patientRegInfoDto.getPatientRegDocDtoList())) {
        for (PatientRegDocDto patientRegDocDto : patientRegInfoDto.getPatientRegDocDtoList()) {
          PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
          patientRegDoc.setPatientRegInfo(savedPatientRegInfo);
          PatientRegDoc savedPatientRegDoc = patientRegDocRepository.save(patientRegDoc);
          PatientRegDocDto patientRegDocDto1 = PatientRegDocTransformService.mapPatientRegDocDto(savedPatientRegDoc, new PatientRegDocDto());
          patientRegDocDtoList.add(patientRegDocDto1);
        }
      }
      var t = PatientRegInfoTransformService.mapPatientRegInfoDto(savedPatientRegInfo, new PatientRegInfoDto());
      t.setPatientRegDocDtoList(patientRegDocDtoList);
      return t;
    }
  }

  public String getDghsHealthId(PatientRegInfoDto patientRegInfoDto) {
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionDghsId())) {
      System.out.println("Must have division id");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictDghsId())) {
      System.out.println("Must have district id");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaDghsId())) {
      System.out.println("Must have upazila id");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress())) {
      System.out.println("Must have present address");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())
      && Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())) {
      System.out.println("Must have Nid or brn");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())) {
      System.out.println("Must have gender");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())) {
      System.out.println("Must have patient name");
      return null;
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())) {
      System.out.println("Must have date of birth");
      return null;
    }

    if (!appConfiguration.getDghsHealthIdGenerationFlag()) {
      System.out.println("DGHS health id generation is turn off");
      return null;
    } else {
      System.out.println("DGHS health id generation is turn on");
    }
    if (Objects.isNull(dghsAccessToken) ||
      (Objects.nonNull(dghsAccessTokenAt) && dghsAccessTokenAt.until(LocalDateTime.now(), ChronoUnit.SECONDS) > 5 * 60)) {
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
        System.out.println(response2.getStatusCode());
        System.out.println(response2.getBody().getAccess_token());
        this.dghsAccessToken = response2.getBody().getAccess_token();
        this.dghsAccessTokenAt = LocalDateTime.now();
      } catch (RuntimeException re) {
        dghsAccessToken = null;
        re.printStackTrace();
      }
    } else {
      System.out.println("Not calling DGHS Auth API, because Access token is still valid ");
    }
    if (Objects.nonNull(this.dghsAccessToken)) {
      HttpHeaders headers3 = new HttpHeaders();
      headers3.add("Content-Type", "application/json");
      headers3.add("X-Auth-Token", this.dghsAccessToken);
      headers3.add("client-id", appConfiguration.getDghsNidClientId());
      headers3.add("from", appConfiguration.getDghsNidEmail());
      HealthIdRequest healthIdRequest = new HealthIdRequest();
      if(Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())){
        healthIdRequest.setNid(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      }else if(Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())){
        healthIdRequest.setNid("");
        healthIdRequest.setBin_brn(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber());
      }else{
        return null;
      }

      healthIdRequest.setGiven_name(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      String tempGender;
      if (Objects.equals(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName().toLowerCase(), "male")) {
        tempGender = "M";
      } else if (Objects.equals(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName().toLowerCase(), "female")) {
        tempGender = "F";
      } else {
        tempGender = "O";
      }
      healthIdRequest.setGender(tempGender);
      healthIdRequest.setGiven_name(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      healthIdRequest.setDate_of_birth(patientRegInfoDto.getPatientRegInfoBasicDto().getDob());
      healthIdRequest.setPresent_address(new HealthIdRequestPresentAddress(
        patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionDghsId(),
        patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictDghsId(),
        patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaDghsId(),
        patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress()
      ));
      healthIdRequest.setPhone_number(new HealthIdRequestPhoneNumber(
        patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber()));
      HttpEntity<HealthIdRequest> entity3 = new HttpEntity<>(healthIdRequest, headers3);
      try {
        ResponseEntity<HealthIdResponse> response3 = restTemplate.exchange(
          appConfiguration.getDghsHealthIdGenerationLink(), HttpMethod.POST, entity3, HealthIdResponse.class);
        if (response3.getStatusCodeValue() == 201) {
          return response3.getBody().getId();
        } else {
          return null;
        }
      } catch (RuntimeException re) {
        re.printStackTrace();
        return null;
      }
    } else {
      return null;
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public PatientRegInfoDto updateRegistrationByEmployee(PatientRegInfoDto patientRegInfoDto) {
    this.patientRegInfoValidatorService.patientRegInfoValidationOnUpdateByEmployee(patientRegInfoDto);
    if (Objects.equals(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey(), PatientRelationTypeEnum.SELF)
      && checkSelfPatientRelationTypeExist(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber(), patientRegInfoDto.getId())) {
      throw new UserInformException("Can not have more than one self");
    }
    PatientRegInfo patientRegInfoFromDb = entityValidationService.validatePatientRegInfo(patientRegInfoDto.getId());
    PatientRegInfo newPatientRegInfo = PatientRegInfoTransformService.mapPatientRegInfoByPatient(patientRegInfoFromDb, patientRegInfoDto);
    newPatientRegInfo.setPatientRegId(patientRegInfoFromDb.getPatientRegId());
    newPatientRegInfo.setRegistrationDate(patientRegInfoFromDb.getRegistrationDate());
    PatientRegInfo updatedPatientRegInfo = patientRegInfoRepository.save(newPatientRegInfo);
    this.deletePatientRegDocThoseAreNotInDtoList(patientRegInfoDto.getId(), patientRegInfoDto.getPatientRegDocDtoList());
    List<PatientRegDocDto> patientRegDocDtoList = new ArrayList<>();
    if (!CollectionUtils.isEmpty(patientRegInfoDto.getPatientRegDocDtoList())) {
      for (PatientRegDocDto patientRegDocDto : patientRegInfoDto.getPatientRegDocDtoList()) {
        PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
        patientRegDoc.setPatientRegInfo(updatedPatientRegInfo);
        //PatientRegDoc updatedPatientRegDoc;
        if (patientRegDoc.getId().contains("Temp###")) {
          patientRegDoc.setId(null);
          PatientRegDoc updatedPatientRegDoc = patientRegDocRepository.save(patientRegDoc);
          PatientRegDocDto patientRegDocDto1 = PatientRegDocTransformService
            .mapPatientRegDocDto(updatedPatientRegDoc, new PatientRegDocDto());
          patientRegDocDtoList.add(patientRegDocDto1);
        } else {
          patientRegDocDtoList.add(patientRegDocDto);
        }
      }
    }
    var t3 = mapPatientRegInfoDto(patientRegInfoFromDb, new PatientRegInfoDto());
    t3.setPatientRegDocDtoList(patientRegDocDtoList);
    return t3;
  }

  @org.springframework.transaction.annotation.Transactional
  public PatientRegInfoDto updateRegistrationByPatient(PatientRegInfoDto patientRegInfoDto) {
    this.patientRegInfoValidatorService.patientRegInfoValidationOnUpdateByPatient(patientRegInfoDto);
    if (Objects.equals(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey(), PatientRelationTypeEnum.SELF)
      && checkSelfPatientRelationTypeExistByPatientAccountId(
      currentPatientAccountProvider.getCurrentPatientAccount().getId(), patientRegInfoDto.getId())) {
      throw new UserInformException("Can not have more than one self");
    }
    PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientRegInfoDto.getId());
    PatientRegInfo newPatientRegInfo = PatientRegInfoTransformService.mapPatientRegInfo(patientRegInfo, patientRegInfoDto);
    newPatientRegInfo.setPatientRegId(patientRegInfo.getPatientRegId());
    newPatientRegInfo.setRegistrationDate(patientRegInfo.getRegistrationDate());
    if (Objects.nonNull(currentPatientAccountProvider.getCurrentPatientAccount()) &&
      Objects.nonNull(currentPatientAccountProvider.getCurrentPatientAccount().getId())) {
      newPatientRegInfo.setPatientAccount(new PatientAccount(currentPatientAccountProvider.getCurrentPatientAccount().getId()));
    }
    PatientRegInfo updatedPatientRegInfo = patientRegInfoRepository.save(newPatientRegInfo);
    this.deletePatientRegDocThoseAreNotInDtoList(patientRegInfoDto.getId(), patientRegInfoDto.getPatientRegDocDtoList());
    List<PatientRegDocDto> patientRegDocDtoList = new ArrayList<>();
    if (!CollectionUtils.isEmpty(patientRegInfoDto.getPatientRegDocDtoList())) {
      for (PatientRegDocDto patientRegDocDto : patientRegInfoDto.getPatientRegDocDtoList()) {
        PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
        patientRegDoc.setPatientRegInfo(updatedPatientRegInfo);
        if (patientRegDoc.getId().contains("Temp###")) {
          patientRegDoc.setId(null);
          PatientRegDoc updatedPatientRegDoc = patientRegDocRepository.save(patientRegDoc);
          PatientRegDocDto patientRegDocDto1 = PatientRegDocTransformService
            .mapPatientRegDocDto(updatedPatientRegDoc, new PatientRegDocDto());
          patientRegDocDtoList.add(patientRegDocDto1);
        } else {
          patientRegDocDtoList.add(patientRegDocDto);
        }
      }
    }
    var t3 = mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto());
    t3.setPatientRegDocDtoList(patientRegDocDtoList);
    return t3;
  }

  @org.springframework.transaction.annotation.Transactional
  public Boolean updateRelationshipByPatient(List<PatientRelationshipRequestDto> patientRelationshipRequestDtoList) {
    if (patientRelationshipRequestDtoList.stream().filter(e ->
      Objects.nonNull(e.getPatientRelationTypeEnumKey()) &&
        e.getPatientRelationTypeEnumKey().equals(PatientRelationTypeEnum.SELF)).count() > 1) {
      throw new UserInformException("Already have one Self,Can not have more than one Self");
    }
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    List<PatientRegInfo> patientRegInfoListFromDb = new JPAQuery<PatientRegInfo>(entityManager)
      .from(qPatientRegInfo)
      .where(qPatientRegInfo.patientAccountId.eq(this.currentPatientAccountProvider.getCurrentPatientAccount().getId()))
      .fetch();
    boolean hasSelfInPatientRegInfoFromDbByCurrentPatientAccountId = patientRegInfoListFromDb.stream().filter(e -> Objects.nonNull(e.getPatientRelationTypeEnumKey())
      && Objects.equals(e.getPatientRelationTypeEnumKey(), PatientRelationTypeEnum.SELF)).count() > 0;
    //if patientRelationshipRequestDtoList has a self and in patientRegInfoList by current patientAccountInfo has a self then error
    if (hasSelfInPatientRegInfoFromDbByCurrentPatientAccountId && patientRelationshipRequestDtoList.stream().filter(e ->
      Objects.nonNull(e.getPatientRelationTypeEnumKey()) &&
        e.getPatientRelationTypeEnumKey().equals(PatientRelationTypeEnum.SELF)).count() > 0) {
      throw new UserInformException("Already have one Self,Can not have more than one Self");
    }
    if (Objects.nonNull(this.currentPatientAccountProvider.getCurrentPatientAccount())) {
      for (PatientRelationshipRequestDto patientRelationshipRequestDto : patientRelationshipRequestDtoList) {
        if (Objects.nonNull(patientRelationshipRequestDto.getPatientRelationTypeEnumKey())) {
          PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientRelationshipRequestDto.getPatientRegInfoId());
          patientRegInfo.setPatientRelationTypeEnumKey(patientRelationshipRequestDto.getPatientRelationTypeEnumKey());
          patientRegInfo.setPatientRelationTypeEnumValue(patientRelationshipRequestDto.getPatientRelationTypeEnumValue());
          patientRegInfo.setPatientAccount(new PatientAccount(this.currentPatientAccountProvider.getCurrentPatientAccount().getId()));
          this.patientRegInfoRepository.save(patientRegInfo);
        }
      }
      return true;
    }
    return false;
  }

  @org.springframework.transaction.annotation.Transactional
  public boolean checkSelfPatientRelationTypeExist(String phoneNumber) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfoList = query.from(qPatientRegInfo)
      .where(qPatientRegInfo.phoneNumber.eq(phoneNumber)
        .and(qPatientRegInfo.patientRelationTypeEnumKey.eq(PatientRelationTypeEnum.SELF))
      ).fetch();
    return !CollectionUtils.isEmpty(patientRegInfoList);
  }

  @org.springframework.transaction.annotation.Transactional
  public boolean checkSelfPatientRelationTypeExist(String phoneNumber, String patientRegInfoId) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfoList = query.from(qPatientRegInfo)
      .where(qPatientRegInfo.phoneNumber.eq(phoneNumber)
        .and(qPatientRegInfo.patientRelationTypeEnumKey.eq(PatientRelationTypeEnum.SELF))
        .and(qPatientRegInfo.id.ne(patientRegInfoId))
      ).fetch();
    return !CollectionUtils.isEmpty(patientRegInfoList);
  }

  @org.springframework.transaction.annotation.Transactional
  public boolean checkSelfPatientRelationTypeExistByPatientAccountId(String patientAccountId, String patientRegInfoId) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfoList = query.from(qPatientRegInfo)
      .where(qPatientRegInfo.patientAccountId.eq(patientAccountId)
        .and(qPatientRegInfo.patientRelationTypeEnumKey.eq(PatientRelationTypeEnum.SELF))
        .and(qPatientRegInfo.id.ne(patientRegInfoId))
      ).fetch();
    return !CollectionUtils.isEmpty(patientRegInfoList);
  }

  @org.springframework.transaction.annotation.Transactional
  public void deletePatientRegDocThoseAreNotInDtoList(String patientRegInfoId, List<PatientRegDocDto> patientRegDocDtoList) {
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final JPAQuery<PatientRegDoc> query = new JPAQuery<>(entityManager);
    List<PatientRegDoc> patientRegDocList = query
      .from(qPatientRegDoc)
      .where(qPatientRegDoc.patientRegInfoId.eq(patientRegInfoId))
      .fetch();
    //if doc id list from db is not in dto list , then delete id form db
    for (PatientRegDoc patientRegDoc : patientRegDocList) {
      if (!isInList(patientRegDoc.getId(), patientRegDocDtoList)) {
        this.patientRegDocRepository.deleteById(patientRegDoc.getId());
      }
    }
  }

  public Boolean isInList(String patientRegDocId, List<PatientRegDocDto> patientRegDocDtoList) {
    for (PatientRegDocDto patientRegDocDto : patientRegDocDtoList) {
      if (patientRegDocId.equals(patientRegDocDto.getId())) {
        return true;
      }
    }
    return false;
  }

  public String patientRegIdGenerator() {
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String hospitalValue = "R" + "01" + year + month;
      PatientRegInfo patientRegInfoDb = this.getFirstPatientRegInfoByPatientRegId(hospitalValue);
      String patientRegIdAuto;
      if (null != patientRegInfoDb) {
        patientRegIdAuto = hospitalValue + StringUtil.joinerStringLastPartIncrement(patientRegInfoDb.getPatientRegId(), 6, 1);
      } else {
        patientRegIdAuto = hospitalValue + StringUtil.intToZeroAddedString(1, 6);
      }
      return patientRegIdAuto;
    }
  }

  public PatientRegInfo getFirstPatientRegInfoByPatientRegId(String patientRegId) {
    synchronized (this) {
      final QPatientRegInfo patientRegInfo = QPatientRegInfo.patientRegInfo;
      final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
      return query.from(patientRegInfo)
        .where(patientRegInfo.patientRegId.like("%" + patientRegId + "%"))
        .orderBy(patientRegInfo.patientRegId.desc())
        .fetchFirst();
    }
  }

  public ResponseEntity<ApiResponse<FileInfoDto>> savePatientProfileImage(MultipartFile file) {
    return fileService.fileUpload(file, FileCategoryEnum.PatientProfilePicture.toString());
  }

  public byte[] getPatientProfileImage(String registrationId) {
    patientRegInfoRepository.findById(registrationId)
      .orElseThrow(() -> new UserInformException(
        String.format("PatientRegInfo not found with id [%s]", registrationId)));
    return fileService.getFile("patientRegInfo.get()");
  }

  public ResponseEntity<ApiResponse<FileInfoDto>> saveRegistrationDoc(MultipartFile file) {
    return fileService.fileUpload(file, FileCategoryEnum.PatientRegistrationRelatedFile.toString());
  }

  public byte[] getRegistrationDoc(String registrationId) {
    patientRegInfoRepository.findById(registrationId)
      .orElseThrow(() -> new UserInformException(
        String.format("PatientRegInfo not found with id [%s]", registrationId)));
    return fileService.getFile("patientRegInfo.get()");
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePatientRegInfo(String id) {
    Optional<PatientRegInfo> registrationOptional = patientRegInfoRepository.findById(id);
    if (registrationOptional.isEmpty()) {
      throw new UserInformException(String.format("PatientRegInfo not found with id [%s]", id));
    }
    registrationOptional.ifPresent(registration -> {
      registration.setEnabled(false);
      patientRegInfoRepository.save(registration);
    });
  }

  public PatientRegInfoDto getPatientRegInfoById(String id) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfo = query
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientRegDocList, qPatientRegDoc).fetchJoin()
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .where(qPatientRegInfo.id.eq(id))
      .fetchFirst();
    if (Objects.isNull(patientRegInfo)) {
      throw new UserInformException("PatientRegInfo not found by id");
    }
    PatientRegInfoDto patientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto());
    if (!CollectionUtils.isEmpty(patientRegInfo.getPatientRegDocList())) {
      List<PatientRegDocDto> patientRegDocDtoList = patientRegInfo.getPatientRegDocList().stream()
        .map(e -> PatientRegDocTransformService.mapPatientRegDocDto(e, new PatientRegDocDto()))
        .collect(Collectors.toList());
      patientRegInfoDto.setPatientRegDocDtoList(patientRegDocDtoList);
    }
    return patientRegInfoDto;
  }

  public PatientRegInfoDto getOnePatientRegInfo(PatientRegistrationSearchDto searchDto) {
    if (StringUtils.isEmpty(searchDto.getPatientRegId()) && StringUtils.isEmpty(searchDto.getId())) {
      throw new UserInformException("Need patient reg id or id");
    }
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicateByIdOrPatientRegId(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfo = query.from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .where(predicate)
      .fetchFirst();
    if (Objects.isNull(patientRegInfo)) {
      throw new UserInformException("PatientAccount Registration not found.");
    }
    return mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto());
  }

  public Page<PatientRegInfoDto> searchPatientRegInfo(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    Pageable pageable = PageRequest.of(
      searchDto.getPage(), searchDto.getSize(),
      Sort.by("registrationDate").descending());
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientRegInfo.class));
    List<PatientRegInfo> patientRegInfoList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPatientRegInfo)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PatientRegInfoDto> patientRegInfoDtoList = patientRegInfoList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(patientRegInfoDtoList, pageable, query.fetchCount());
  }

  public Page<PatientRegInfoDto> searchPatientRegInfoForPatient() {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    List<PatientRegInfo> patientRegInfoList = query.from(qPatientRegInfo)
      .where(qPatientRegInfo.phoneNumber.eq(currentPatientAccountProvider.getCurrentPatientAccount().getMobile())
        .or(qPatientRegInfo.patientAccountId.eq(currentPatientAccountProvider.getCurrentPatientAccount().getId())))
      .orderBy(qPatientRegInfo.createdDate.desc())
      .limit(50)
      .offset(0)

      .fetch();
    List<PatientRegInfoDto> patientRegInfoDtoList = patientRegInfoList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(patientRegInfoDtoList, PageRequest.of(0, 500), query.fetchCount());
  }

  public Page<PatientRegInfoDto> getAllPatientRegInfoList(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var resultPageList = query
      .from(qPatientRegInfo)
      .where(predicate)
      .fetch();
    List<PatientRegInfoDto> resultList = resultPageList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PatientRegInfoDto> searchPatientRegInfoWithAccount(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    Pageable pageable = PageRequest.of(
      searchDto.getPage(), searchDto.getSize(),
      Sort.by("registrationDate").descending());
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientRegInfo.class));
    List<PatientRegInfo> patientRegInfoList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PatientRegInfoDto> patientRegInfoDtoList = patientRegInfoList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDtoWithAccount(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(patientRegInfoDtoList, pageable, query.fetchCount());
  }

  public Page<PatientRegInfoDto> getAllPatientRegInfoWithAccountList(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var resultPageList = query
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .where(predicate)
      .fetch();
    List<PatientRegInfoDto> resultList = resultPageList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDtoWithAccount(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PatientRegInfoDto> searchPatientRegInfoWithAccountAndDoc(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    Pageable pageable = PageRequest.of(
      searchDto.getPage(), searchDto.getSize(),
      Sort.by("registrationDate").descending());
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientRegInfo.class));
    List<PatientRegInfo> patientRegInfoList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .leftJoin(qPatientRegInfo.patientRegDocList, qPatientRegDoc).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PatientRegInfoDto> patientRegInfoDtoList = patientRegInfoList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(patientRegInfoDtoList, pageable, query.fetchCount());
  }

  public Page<PatientRegInfoDto> getAllPatientRegInfoWithAccountAndDocList(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var resultPageList = query
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .leftJoin(qPatientRegInfo.patientRegDocList, qPatientRegDoc).fetchJoin()
      .where(predicate)
      .fetch();
    List<PatientRegInfoDto> resultList = resultPageList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDtoWithAccountAndDoc(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PatientRegInfoDto> searchPatientRegInfoWithDoc(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    Pageable pageable = PageRequest.of(
      searchDto.getPage(), searchDto.getSize(),
      Sort.by("registrationDate").descending());
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientRegInfo.class));
    List<PatientRegInfo> patientRegInfoList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientRegDocList, qPatientRegDoc).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PatientRegInfoDto> patientRegInfoDtoList = patientRegInfoList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDtoWithDoc(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(patientRegInfoDtoList, pageable, query.fetchCount());
  }

  public Page<PatientRegInfoDto> getAllPatientRegInfoWithDocList(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientRegDoc qPatientRegDoc = QPatientRegDoc.patientRegDoc;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var resultPageList = query
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientRegDocList, qPatientRegDoc).fetchJoin()
      .where(predicate)
      .fetch();
    List<PatientRegInfoDto> resultList = resultPageList.stream()
      .map(patientRegInfo -> mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public byte[] generateRegistrationSlip(String id) throws IOException, JRException {
    InputStream reportFile = functionInputStream.apply("/reports/jrxml/appointment_slip_bn.jrxml");
    InputStream bannerLogoFile = functionInputStream.apply("/reports/images/somch_logo.png");
    PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(id);
    Map<String, Object> params = new HashMap<>();
    params.put("registrationNo", patientRegInfo.getPatientRegId());
    params.put("patientName", patientRegInfo.getPatientName().toUpperCase());
    params.put("gender", patientRegInfo.getGenderName());
    params.put("dob", "" + patientRegInfo.getDob());
    params.put("phoneNo", patientRegInfo.getPhoneNumber());
    params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));
    params.put("logo", ImageIO.read(bannerLogoFile));
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] generatePatientIdCard(String patientRegId) {
    try {
      InputStream reportFile = functionInputStream.apply("/reports/jrxml/patient_id_card.jrxml");
      PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientRegId);
      var params = new HashMap<String, Object>();
      params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
      params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
      params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
      params.put("frontImage", reportResourceService.getResource(ReportResourceEnum.FRONT_IMAGE));
      params.put("backImage", reportResourceService.getResource(ReportResourceEnum.BACK_IMAGE));
      params.put("issueDate", reportResourceService.getFormattedDate(patientRegInfo.getCreatedDate()));
      JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        new JRBeanCollectionDataSource(Collections.singleton(patientRegInfo)));
      return JasperExportManager.exportReportToPdf(jasperPrint);
    } catch (Exception e) {
      log.error("Error in printing patient id card {}", e.getMessage());
    }
    return new byte[0];
  }


  public byte[] generatePatientIdCardLedger(String patientId) throws JRException, IOException {
    InputStream reportFile = functionInputStream.apply("/reports/jrxml/patient_id_card_ledger_bn.jrxml");
    PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientId);
    var params = new HashMap<String, Object>();
    if (Objects.nonNull(patientRegInfo.getProfileImageFileId())) {
      byte[] patientImage = fileService.getFile(patientRegInfo.getProfileImageFileId());
      params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO_SM));
      if (patientImage.length != 0) {
        System.out.println("patientImage.length != 0");
        params.put("patientImage", ImageIO.read(new ByteArrayInputStream(patientImage)));
      } else {
        System.out.println("patientImage.length == 0");
        params.put("patientImage", ImageIO.read(functionInputStream.apply("/reports/images/avaterImage.jpg")));
      }
    } else {
      params.put("patientImage", ImageIO.read(functionInputStream.apply("/reports/images/avaterImage.jpg")));
    }
    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("frontImage", reportResourceService.getResource(ReportResourceEnum.FRONT_IMAGE));
    params.put("backImage", reportResourceService.getResource(ReportResourceEnum.BACK_IMAGE));
    params.put("bccLogo", reportResourceService.getResource(ReportResourceEnum.BCC_LOGO));
    params.put("sustLogo", reportResourceService.getResource(ReportResourceEnum.SUST_LOGO));
    params.put("issueDate", reportResourceService.getFormattedDate(patientRegInfo.getCreatedDate()));
    var patientRegInfoReportDto = PatientRegInfoReportDto.builder()
      .patientRegId(patientRegInfo.getPatientRegId())
      .dghsHealthId(Objects.requireNonNullElse(patientRegInfo.getDghsHealthId(), ""))
      .patientName(patientRegInfo.getPatientName())
      .bloodGroupName(patientRegInfo.getBloodGroupName())
      .genderName(patientRegInfo.getGenderName())
      .dob(patientRegInfo.getDob() != null ? DateUtility.getStringFromDate(patientRegInfo.getDob(), "dd/MM/yyyy") : "")
      .build();
    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager
        .compileReport(reportFile), params,
      new JRBeanCollectionDataSource(Collections.singleton(patientRegInfoReportDto)));
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public List<EnumDto> getRegistrationTypeEnumList() {
    return RegistrationTypeEnum.getEnumListWithKeyAndValue().stream()
      .map(le -> new EnumDto()
        .setEnumKey(le.getValue0())
        .setEnumValue(le.getValue1())
      )
      .collect(Collectors.toList());
  }

  public List<EnumDto> getPatientRelationTypeEnumList() {
    return PatientRelationTypeEnum.getEnumListWithKeyAndValue().stream()
      .map(le -> new EnumDto()
        .setEnumKey(le.getValue0())
        .setEnumValue(le.getValue1())
      )
      .collect(Collectors.toList());
  }

  public List<EnumDto> getPatientTypeEnumList() {
    return PatientTypeEnum.getEnumListWithKeyAndValue().stream()
      .map(le -> new EnumDto()
        .setEnumKey(le.getValue0())
        .setEnumValue(le.getValue1())
      )
      .collect(Collectors.toList());
  }

  @org.springframework.transaction.annotation.Transactional
  public PrivilegeStatusRequest privilegeStatus(String patientId, PrivilegeStatusRequest privilegeStatusRequest) {
    PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientId);
    patientRegInfo.setRejectReason(privilegeStatusRequest.getRejectReason());
    patientRegInfo.setApproveReason(privilegeStatusRequest.getApproveReason());
    if (privilegeStatusRequest.getStatus().equals("reject")) {
      patientRegInfo.setPrivilegedPatientApproved(false);
    }
    if (privilegeStatusRequest.getStatus().equals("approve")) {
      patientRegInfo.setPrivilegedPatientApproved(true);
    }
    patientRegInfoRepository.save(patientRegInfo);
    return privilegeStatusRequest;
  }

  public byte[] printEmergencyRegisteredPatientList(PatientRegistrationSearchDto searchDto) {
    InputStream reportFile = functionInputStream.apply("/reports/jrxml/emergency_patient_list_report.jrxml");
    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("startDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("endDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    List<PatientRegInfo> patientRegInfoList = patientRegInfoQueryService.getPatientRegInfoList(searchDto);
    List<EmergencyPatientRegInfoReportDto> emergencyPatientRegInfoReportDtoList =
      PatientRegInfoTransformService.toEmergencyPatientRegInfoReportDtoList(patientRegInfoList).stream()
        .map(itm -> {
          itm.setStatus(getStatus(itm));
          return itm;
        })
        .sorted(Comparator.comparing(EmergencyPatientRegInfoReportDto::getRegistrationDate, Comparator.nullsFirst(Comparator.naturalOrder()))
          .thenComparing(EmergencyPatientRegInfoReportDto::getPatientCategory))
        .collect(Collectors.toList());
    try {
      JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager
        .compileReport(reportFile), params, !CollectionUtils.isEmpty(emergencyPatientRegInfoReportDtoList) ?
        new JRBeanCollectionDataSource(emergencyPatientRegInfoReportDtoList) : new JREmptyDataSource());
      return JasperExportManager.exportReportToPdf(jasperPrint);
    } catch (JRException e) {
      throw new UserInformException("Jasper report exception");
    }
  }

  public static String getStatus(EmergencyPatientRegInfoReportDto patientRegInfo) {
    if (patientRegInfo.getPatientTypeEnumKey().equals(PatientTypeEnum.GENERAL)) {
      return "Approved";
    }
    if (!patientRegInfo.getPatientTypeEnumKey().equals(PatientTypeEnum.GENERAL)
      && Objects.nonNull(patientRegInfo.getPrivilegedPatientApproved())
      && patientRegInfo.getPrivilegedPatientApproved()) {
      return "Approved";
    }
    if (!patientRegInfo.getPatientTypeEnumKey().equals(PatientTypeEnum.GENERAL)
      && Objects.nonNull(patientRegInfo.getPrivilegedPatientApproved())
      && !patientRegInfo.getPrivilegedPatientApproved()) {
      return "Rejected";
    }
    return "Approved";
  }

}
