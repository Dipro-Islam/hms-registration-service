package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.dto.registration_service.PatientRegDocDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoCoDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoContactDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoEmergencyContactDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoOtherDto;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.dto.report.EmergencyPatientRegInfoReportDto;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.entity.PatientRegDoc;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.service.enums.PatientCategoryEnum;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.registration.service.transform.PatientTransformService.mapPatientDto;

public class PatientRegInfoTransformService {

  public static PatientRegInfoDto mapPatientRegInfoDto(
    PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {

    PatientRegInfoBasicDto patientRegInfoBasicDto = new PatientRegInfoBasicDto();
    patientRegInfoBasicDto.setPatientRegId(patientRegInfo.getPatientRegId());
    patientRegInfoBasicDto.setPatientName(patientRegInfo.getPatientName());
    patientRegInfoBasicDto.setDob(patientRegInfo.getDob() == null ? null :
      DateUtility.getStringFromDate(patientRegInfo.getDob(), "yyyy-MM-dd"));
    patientRegInfoBasicDto.setGenderId(patientRegInfo.getGenderId());
    patientRegInfoBasicDto.setGenderName(patientRegInfo.getGenderName());
    patientRegInfoBasicDto.setBloodGroupId(patientRegInfo.getBloodGroupId());
    patientRegInfoBasicDto.setBloodGroupName(patientRegInfo.getBloodGroupName());
    patientRegInfoBasicDto.setMaritalStatusId(patientRegInfo.getMaritalStatusId());
    patientRegInfoBasicDto.setMaritalStatusName(patientRegInfo.getMaritalStatusName());
    patientRegInfoBasicDto.setNationalId(patientRegInfo.getNationalId());
    patientRegInfoBasicDto.setPassportNumber(patientRegInfo.getPassportNumber());
    patientRegInfoBasicDto.setBirthCertificateNumber(patientRegInfo.getBirthCertificateNumber());
    patientRegInfoBasicDto.setGovtIdType(patientRegInfo.getGovtIdType());
    patientRegInfoBasicDto.setRegistrationDate(patientRegInfo.getRegistrationDate());
    patientRegInfoBasicDto.setProfileImageFileId(patientRegInfo.getProfileImageFileId());
    patientRegInfoBasicDto.setRegistrationTypeEnumKey(patientRegInfo.getRegistrationTypeEnumKey());
    patientRegInfoBasicDto.setRegistrationTypeEnumValue(patientRegInfo.getRegistrationTypeEnumKey() != null ? patientRegInfo.getRegistrationTypeEnumKey().getValue() : null);
    patientRegInfoBasicDto.setPatientTypeEnumKey(patientRegInfo.getPatientTypeEnumKey());
    patientRegInfoBasicDto.setPatientTypeEnumValue(patientRegInfo.getPatientTypeEnumKey() != null ? patientRegInfo.getPatientTypeEnumKey().getValue() : null);
    patientRegInfoBasicDto.setPatientRelationTypeEnumKey(patientRegInfo.getPatientRelationTypeEnumKey());
    patientRegInfoBasicDto.setPatientRelationTypeEnumValue(patientRegInfo.getPatientRelationTypeEnumKey() != null ? patientRegInfo.getPatientRelationTypeEnumKey().getValue() : null);
    patientRegInfoBasicDto.setPrivilegedPatientApproved(patientRegInfo.getPrivilegedPatientApproved());
    patientRegInfoBasicDto.setRejectReason(patientRegInfo.getRejectReason());
    patientRegInfoBasicDto.setApproveReason(patientRegInfo.getApproveReason());
    patientRegInfoBasicDto.setIsJhonDoe(patientRegInfo.getIsJhonDoe());

    PatientRegInfoOtherDto patientRegInfoOtherDto = new PatientRegInfoOtherDto();
    patientRegInfoOtherDto.setNationalityId(patientRegInfo.getNationalityId());
    patientRegInfoOtherDto.setNationalityName(patientRegInfo.getNationalityName());
    patientRegInfoOtherDto.setReligionId(patientRegInfo.getReligionId());
    patientRegInfoOtherDto.setReligionName(patientRegInfo.getReligionName());
    patientRegInfoOtherDto.setOccupationId(patientRegInfo.getOccupationId());
    patientRegInfoOtherDto.setOccupationName(patientRegInfo.getOccupationName());
    patientRegInfoOtherDto.setIdentityMark(patientRegInfo.getIdentityMark());

    PatientRegInfoCoDto patientRegInfoCoDto = new PatientRegInfoCoDto();
    patientRegInfoCoDto.setCoName(patientRegInfo.getCoName());
    patientRegInfoCoDto.setCoRelationshipEnumKey(patientRegInfo.getCoRelationshipEnumKey());
    patientRegInfoCoDto.setCoRelationshipEnumValue(patientRegInfo.getCoRelationshipEnumKey() != null ? patientRegInfo.getCoRelationshipEnumKey().getValue() : null);
    patientRegInfoCoDto.setCoPhoneNumber(patientRegInfo.getCoPhoneNumber());

    PatientRegInfoContactDto patientRegInfoContactDto = new PatientRegInfoContactDto();
    patientRegInfoContactDto.setPhoneNumber(patientRegInfo.getPhoneNumber());
    patientRegInfoContactDto.setEmail(patientRegInfo.getEmail());
    patientRegInfoContactDto.setPassportNumber(patientRegInfo.getPassportNumber());
    patientRegInfoContactDto.setBirthCertificateNumber(patientRegInfo.getBirthCertificateNumber());

    patientRegInfoContactDto.setPresentAddressDivision(patientRegInfo.getPresentAddressDivision());
    patientRegInfoContactDto.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
    patientRegInfoContactDto.setPresentAddressUpazila(patientRegInfo.getPresentAddressUpazila());
    patientRegInfoContactDto.setPresentAddress(patientRegInfo.getPresentAddress());
    patientRegInfoContactDto.setPresentDivisionId(patientRegInfo.getPresentDivisionId());
    patientRegInfoContactDto.setPresentDivisionDghsId(patientRegInfo.getPresentDivisionDghsId());
    patientRegInfoContactDto.setPresentDistrictId(patientRegInfo.getPresentDistrictId());
    patientRegInfoContactDto.setPresentDistrictDghsId(patientRegInfo.getPresentDistrictDghsId());
    patientRegInfoContactDto.setPresentUpazilaId(patientRegInfo.getPresentUpazilaId());
    patientRegInfoContactDto.setPresentUpazilaDghsId(patientRegInfo.getPresentUpazilaDghsId());

    patientRegInfoContactDto.setPermanentDivisionId(patientRegInfo.getPermanentDivisionId());
    patientRegInfoContactDto.setPermanentDistrictId(patientRegInfo.getPermanentDistrictId());
    patientRegInfoContactDto.setPermanentUpazilaId(patientRegInfo.getPermanentUpazilaId());
    patientRegInfoContactDto.setPermanentAddressDivision(patientRegInfo.getPermanentAddressDivision());
    patientRegInfoContactDto.setPermanentAddressDistrict(patientRegInfo.getPermanentAddressDistrict());
    patientRegInfoContactDto.setPermanentAddressUpazila(patientRegInfo.getPermanentAddressUpazila());
    patientRegInfoContactDto.setPermanentAddress(patientRegInfo.getPermanentAddress());

    PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto = new PatientRegInfoEmergencyContactDto();
    patientRegInfoEmergencyContactDto.setSameAsCo(patientRegInfo.getSameAsCo());
    patientRegInfoEmergencyContactDto.setContactName(patientRegInfo.getEmergencyContractName());
    patientRegInfoEmergencyContactDto.setPhoneNumber(patientRegInfo.getEmergencyContractPhoneNumber());
    patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumKey(patientRegInfo.getEmergencyContractRelationshipEnumKey());
    patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumValue(patientRegInfo.getEmergencyContractRelationshipEnumKey() != null ? patientRegInfo.getEmergencyContractRelationshipEnumKey().getValue() : null);
    patientRegInfoEmergencyContactDto.setAddress(patientRegInfo.getEmergencyContractAddress());


    return patientRegInfoDto
      .setId(patientRegInfo.getId())
      .setPatientRegInfoBasicDto(patientRegInfoBasicDto)
      .setPatientRegInfoOtherDto(patientRegInfoOtherDto)
      .setPatientRegInfoCoDto(patientRegInfoCoDto)
      .setPatientRegInfoContactDto(patientRegInfoContactDto)
      .setPatientRegInfoEmergencyContactDto(patientRegInfoEmergencyContactDto)
      .setEnabled(patientRegInfo.getEnabled())
      .setPatientAccountId(patientRegInfo.getPatientAccountId())
      .setCreatedDate(patientRegInfo.getCreatedDate())
      .setLastModifiedDate(patientRegInfo.getLastModifiedDate())
      .setPatientAccountId(patientRegInfo.getPatientAccountId())
      .setNidVerified(patientRegInfo.getNidVerified())
      .setBrnVerified(patientRegInfo.getBrnVerified())
      .setFullNameEnglishFromNidBrn(patientRegInfo.getFullNameEnglishFromNidBrn())
      .setFullNameBanglaFromNidBrn(patientRegInfo.getFullNameBanglaFromNidBrn())
      .setBinBrnFromNidBrn(patientRegInfo.getBinBrnFromNidBrn())
      .setCitizenNidFromNidBrn(patientRegInfo.getCitizenNidFromNidBrn())
      .setMotherNameBanglaFromNidBrn(patientRegInfo.getMotherNameBanglaFromNidBrn())
      .setMotherNameEnglishFromNidBrn(patientRegInfo.getMotherNameEnglishFromNidBrn())
      .setFatherNameBanglaFromNidBrn(patientRegInfo.getFatherNameBanglaFromNidBrn())
      .setFatherNameEnglishFromNidBrn(patientRegInfo.getFatherNameEnglishFromNidBrn())
      .setVerifyTokenFromNidBrn(patientRegInfo.getVerifyTokenFromNidBrn())
      .setDghsHealthId(patientRegInfo.getDghsHealthId());

  }

  public static PatientRegInfoDto mapPatientRegInfoDtoWithAccount(
    PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {
    PatientRegInfoDto responsePatientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, patientRegInfoDto);
    PatientAccountDto patientAccountDto = mapPatientAccountToPatientAccountDto(patientRegInfo);
    return responsePatientRegInfoDto
      .setPatientAccountDto(Objects.nonNull(patientAccountDto.getId()) ? patientAccountDto : null)
      .setPatientAccountId(patientAccountDto.getId());
  }

  public static PatientRegInfoDto mapPatientRegInfoDtoWithDoc(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {
    PatientRegInfoDto responsePatientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, patientRegInfoDto);
    List<PatientRegDocDto> patientRegDocDtoList = patientRegInfo.getPatientRegDocList().stream().map(patientRegDoc -> mapPatientRegDocDto(patientRegDoc)).collect(Collectors.toList());
    responsePatientRegInfoDto.setPatientRegDocDtoList(patientRegDocDtoList);
    return responsePatientRegInfoDto;
  }

  public static PatientRegInfoDto mapPatientRegInfoDtoWithAccountAndDoc(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {
    PatientRegInfoDto responsePatientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, patientRegInfoDto);
    PatientAccountDto patientAccountDto = mapPatientAccountToPatientAccountDto(patientRegInfo);
    List<PatientRegDocDto> patientRegDocDtoList = patientRegInfo.getPatientRegDocList().stream().map(patientRegDoc -> mapPatientRegDocDto(patientRegDoc)).collect(Collectors.toList());
    return responsePatientRegInfoDto
      .setPatientAccountDto(Objects.nonNull(patientAccountDto.getId()) ? patientAccountDto : null)
      .setPatientAccountId(patientAccountDto.getId())
      .setPatientRegDocDtoList(patientRegDocDtoList);
  }

  public static PatientRegInfo mapPatientRegInfo(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {

    patientRegInfo.setId(patientRegInfoDto.getId());
    patientRegInfo.setNidVerified(patientRegInfoDto.getNidVerified());
    patientRegInfo.setBrnVerified(patientRegInfoDto.getBrnVerified());
    patientRegInfo.setFullNameEnglishFromNidBrn(patientRegInfoDto.getFullNameEnglishFromNidBrn());
    patientRegInfo.setFullNameBanglaFromNidBrn(patientRegInfoDto.getFullNameBanglaFromNidBrn());
    patientRegInfo.setBinBrnFromNidBrn(patientRegInfoDto.getBinBrnFromNidBrn());
    patientRegInfo.setCitizenNidFromNidBrn(patientRegInfoDto.getCitizenNidFromNidBrn());
    patientRegInfo.setMotherNameBanglaFromNidBrn(patientRegInfoDto.getMotherNameBanglaFromNidBrn());
    patientRegInfo.setMotherNameEnglishFromNidBrn(patientRegInfoDto.getMotherNameEnglishFromNidBrn());
    patientRegInfo.setFatherNameBanglaFromNidBrn(patientRegInfoDto.getFatherNameBanglaFromNidBrn());
    patientRegInfo.setFatherNameEnglishFromNidBrn(patientRegInfoDto.getFatherNameEnglishFromNidBrn());
    patientRegInfo.setVerifyTokenFromNidBrn(patientRegInfoDto.getVerifyTokenFromNidBrn());
    patientRegInfo.setDghsHealthId(patientRegInfoDto.getDghsHealthId());

    if (Objects.nonNull(patientRegInfoDto.getPatientAccountId())) {
      patientRegInfo.setPatientAccount(new PatientAccount(patientRegInfoDto.getPatientAccountId()));
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())) {
      patientRegInfo.setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId());
      patientRegInfo.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      patientRegInfo.setDob(LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()));
      patientRegInfo.setGenderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      patientRegInfo.setGenderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      patientRegInfo.setBloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId());
      patientRegInfo.setBloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName());
      patientRegInfo.setNationalId(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      patientRegInfo.setMaritalStatusId(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusId());
      patientRegInfo.setMaritalStatusName(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusName());
      patientRegInfo.setRegistrationDate(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationDate());
      patientRegInfo.setGovtIdType(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType());
      patientRegInfo.setProfileImageFileId(patientRegInfoDto.getPatientRegInfoBasicDto().getProfileImageFileId());
      patientRegInfo.setPatientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey());
      patientRegInfo.setPatientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey().getValue());
      patientRegInfo.setRegistrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey());
      patientRegInfo.setRegistrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey().getValue());
      patientRegInfo.setPatientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey());
      if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())) {
        patientRegInfo.setPatientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey().getValue());
      }
      patientRegInfo.setPrivilegedPatientApproved(patientRegInfoDto.getPatientRegInfoBasicDto().getPrivilegedPatientApproved());
      patientRegInfo.setRejectReason(patientRegInfoDto.getPatientRegInfoBasicDto().getRejectReason());
      patientRegInfo.setApproveReason(patientRegInfoDto.getPatientRegInfoBasicDto().getApproveReason());
      patientRegInfo.setIsJhonDoe(patientRegInfoDto.getPatientRegInfoBasicDto().getIsJhonDoe());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoOtherDto())) {
      patientRegInfo.setNationalityId(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityId());
      patientRegInfo.setNationalityName(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityName());
      patientRegInfo.setReligionId(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionId());
      patientRegInfo.setReligionName(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionName());
      patientRegInfo.setOccupationId(patientRegInfoDto.getPatientRegInfoOtherDto().getOccupationId());
      patientRegInfo.setOccupationName(patientRegInfoDto.getPatientRegInfoOtherDto().getOccupationName());
      patientRegInfo.setIdentityMark(patientRegInfoDto.getPatientRegInfoOtherDto().getIdentityMark());
    }

    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoCoDto())) {
      patientRegInfo.setCoName(patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
      patientRegInfo.setCoRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey());
      patientRegInfo.setCoRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey() != null ?
        patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey().getValue() : null);
      patientRegInfo.setCoPhoneNumber(patientRegInfoDto.getPatientRegInfoCoDto().getCoPhoneNumber());
    }

    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoContactDto())) {
      patientRegInfo.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      patientRegInfo.setEmail(patientRegInfoDto.getPatientRegInfoContactDto().getEmail());
      patientRegInfo.setPassportNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPassportNumber());
      patientRegInfo.setBirthCertificateNumber(patientRegInfoDto.getPatientRegInfoContactDto().getBirthCertificateNumber());

      patientRegInfo.setPresentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision());
      patientRegInfo.setPresentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict());
      patientRegInfo.setPresentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila());
      patientRegInfo.setPresentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress());

      patientRegInfo.setPresentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId());
      patientRegInfo.setPresentDivisionDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionDghsId());
      patientRegInfo.setPresentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId());
      patientRegInfo.setPresentDistrictDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictDghsId());
      patientRegInfo.setPresentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId());
      patientRegInfo.setPresentUpazilaDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaDghsId());

      patientRegInfo.setPermanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId());
      patientRegInfo.setPermanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId());
      patientRegInfo.setPermanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId());

      patientRegInfo.setPermanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision());
      patientRegInfo.setPermanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict());
      patientRegInfo.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
      patientRegInfo.setPermanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoEmergencyContactDto())) {
      patientRegInfo.setSameAsCo(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getSameAsCo());
      patientRegInfo.setEmergencyContractName(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getContactName());
      patientRegInfo.setEmergencyContractPhoneNumber(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getPhoneNumber());
      patientRegInfo.setEmergencyContractRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey());
      patientRegInfo.setEmergencyContractRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey() != null ?
        patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey().getValue() : null);
      patientRegInfo.setEmergencyContractAddress(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getAddress());
    }

    return patientRegInfo;
  }


  public static PatientRegInfo mapPatientRegInfoByPatient(PatientRegInfo patientRegInfoFromDb, PatientRegInfoDto patientRegInfoDto) {
    patientRegInfoFromDb.setId(patientRegInfoDto.getId());

    patientRegInfoFromDb.setNidVerified(patientRegInfoDto.getNidVerified());
    patientRegInfoFromDb.setBrnVerified(patientRegInfoDto.getBrnVerified());
    patientRegInfoFromDb.setFullNameEnglishFromNidBrn(patientRegInfoDto.getFullNameEnglishFromNidBrn());
    patientRegInfoFromDb.setFullNameBanglaFromNidBrn(patientRegInfoDto.getFullNameBanglaFromNidBrn());
    patientRegInfoFromDb.setBinBrnFromNidBrn(patientRegInfoDto.getBinBrnFromNidBrn());
    patientRegInfoFromDb.setCitizenNidFromNidBrn(patientRegInfoDto.getCitizenNidFromNidBrn());
    patientRegInfoFromDb.setMotherNameBanglaFromNidBrn(patientRegInfoDto.getMotherNameBanglaFromNidBrn());
    patientRegInfoFromDb.setMotherNameEnglishFromNidBrn(patientRegInfoDto.getMotherNameEnglishFromNidBrn());
    patientRegInfoFromDb.setFatherNameBanglaFromNidBrn(patientRegInfoDto.getFatherNameBanglaFromNidBrn());
    patientRegInfoFromDb.setFatherNameEnglishFromNidBrn(patientRegInfoDto.getFatherNameEnglishFromNidBrn());
    patientRegInfoFromDb.setVerifyTokenFromNidBrn(patientRegInfoDto.getVerifyTokenFromNidBrn());
    patientRegInfoFromDb.setDghsHealthId(patientRegInfoDto.getDghsHealthId());

    if (Objects.nonNull(patientRegInfoDto.getPatientAccountId())) {
      patientRegInfoFromDb.setPatientAccount(new PatientAccount(patientRegInfoDto.getPatientAccountId()));
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())) {
      patientRegInfoFromDb.setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId());
      patientRegInfoFromDb.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      patientRegInfoFromDb.setDob(LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()));
      patientRegInfoFromDb.setGenderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      patientRegInfoFromDb.setGenderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      patientRegInfoFromDb.setBloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId());
      patientRegInfoFromDb.setBloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName());
      patientRegInfoFromDb.setNationalId(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      patientRegInfoFromDb.setMaritalStatusId(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusId());
      patientRegInfoFromDb.setMaritalStatusName(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusName());
      patientRegInfoFromDb.setRegistrationDate(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationDate());
      patientRegInfoFromDb.setGovtIdType(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType());
      patientRegInfoFromDb.setProfileImageFileId(patientRegInfoDto.getPatientRegInfoBasicDto().getProfileImageFileId());
      patientRegInfoFromDb.setPatientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey());
      patientRegInfoFromDb.setPatientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey().getValue());
      patientRegInfoFromDb.setRegistrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey());
      patientRegInfoFromDb.setRegistrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey().getValue());
      patientRegInfoFromDb.setPatientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey());
      if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey())) {
        patientRegInfoFromDb.setPatientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey().getValue());
      }
//      patientRegInfoFromDb.setPrivilegedPatientApproved(patientRegInfoDto.getPatientRegInfoBasicDto().getPrivilegedPatientApproved());
//      patientRegInfoFromDb.setRejectReason(patientRegInfoDto.getPatientRegInfoBasicDto().getRejectReason());
//      patientRegInfoFromDb.setApproveReason(patientRegInfoDto.getPatientRegInfoBasicDto().getApproveReason());
      patientRegInfoFromDb.setIsJhonDoe(patientRegInfoDto.getPatientRegInfoBasicDto().getIsJhonDoe());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoOtherDto())) {
      patientRegInfoFromDb.setNationalityId(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityId());
      patientRegInfoFromDb.setNationalityName(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityName());
      patientRegInfoFromDb.setReligionId(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionId());
      patientRegInfoFromDb.setReligionName(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionName());
      patientRegInfoFromDb.setOccupationId(patientRegInfoDto.getPatientRegInfoOtherDto().getOccupationId());
      patientRegInfoFromDb.setOccupationName(patientRegInfoDto.getPatientRegInfoOtherDto().getOccupationName());
      patientRegInfoFromDb.setIdentityMark(patientRegInfoDto.getPatientRegInfoOtherDto().getIdentityMark());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoCoDto())) {
      patientRegInfoFromDb.setCoName(patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
      patientRegInfoFromDb.setCoRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey());
      patientRegInfoFromDb.setCoRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey() != null ?
        patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationshipEnumKey().getValue() : null);
      patientRegInfoFromDb.setCoPhoneNumber(patientRegInfoDto.getPatientRegInfoCoDto().getCoPhoneNumber());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoContactDto())) {
      patientRegInfoFromDb.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      patientRegInfoFromDb.setEmail(patientRegInfoDto.getPatientRegInfoContactDto().getEmail());
      patientRegInfoFromDb.setPassportNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPassportNumber());
      patientRegInfoFromDb.setBirthCertificateNumber(patientRegInfoDto.getPatientRegInfoContactDto().getBirthCertificateNumber());
      patientRegInfoFromDb.setPresentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision());
      patientRegInfoFromDb.setPresentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict());
      patientRegInfoFromDb.setPresentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila());
      patientRegInfoFromDb.setPresentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress());
      patientRegInfoFromDb.setPresentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId());
      patientRegInfoFromDb.setPresentDivisionDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionDghsId());
      patientRegInfoFromDb.setPresentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId());
      patientRegInfoFromDb.setPresentDistrictDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictDghsId());
      patientRegInfoFromDb.setPresentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId());
      patientRegInfoFromDb.setPresentUpazilaDghsId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaDghsId());
      patientRegInfoFromDb.setPermanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId());
      patientRegInfoFromDb.setPermanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId());
      patientRegInfoFromDb.setPermanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId());
      patientRegInfoFromDb.setPermanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision());
      patientRegInfoFromDb.setPermanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict());
      patientRegInfoFromDb.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
      patientRegInfoFromDb.setPermanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoEmergencyContactDto())) {
      patientRegInfoFromDb.setSameAsCo(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getSameAsCo());
      patientRegInfoFromDb.setEmergencyContractName(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getContactName());
      patientRegInfoFromDb.setEmergencyContractPhoneNumber(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getPhoneNumber());
      patientRegInfoFromDb.setEmergencyContractRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey());
      patientRegInfoFromDb.setEmergencyContractRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey() != null ?
        patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey().getValue() : null);
      patientRegInfoFromDb.setEmergencyContractAddress(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getAddress());
    }
    return patientRegInfoFromDb;
  }

  private static PatientRegDocDto mapPatientRegDocDto(PatientRegDoc patientRegDoc) {
    PatientRegDocDto patientRegDocDto = new PatientRegDocDto();
    patientRegDocDto.setId(patientRegDoc.getId());
    patientRegDocDto.setPatientRegInfoId(patientRegDoc.getPatientRegInfoId());
    patientRegDocDto.setName(patientRegDoc.getName());
    patientRegDocDto.setFileId(patientRegDoc.getFileId());
    return patientRegDocDto;
  }

  private static PatientAccountDto mapPatientAccountToPatientAccountDto(PatientRegInfo patientRegInfo) {
    PatientAccountDto patientAccountDto = new PatientAccountDto();
    if (Objects.nonNull(patientRegInfo.getPatientAccount()) && Objects.nonNull(patientRegInfo.getPatientAccount().getId())) {
      mapPatientDto(patientRegInfo.getPatientAccount(), patientAccountDto);
    }
    return patientAccountDto;
  }

  public static EmergencyPatientRegInfoReportDto toEmergencyPatientRegInfoReportDto(PatientRegInfo patientRegInfo) {
    return EmergencyPatientRegInfoReportDto.builder()
      .registrationDate(patientRegInfo.getRegistrationDate().toLocalDate())
      .registrationFormattedDate(DateUtility
        .getStringFromDateTime(patientRegInfo.getRegistrationDate(), "dd/MM/yyyy"))
      .patientCategory(Objects.nonNull(patientRegInfo.getIsJhonDoe())
        ? patientRegInfo.getIsJhonDoe() ? PatientCategoryEnum.JOHN_DOE.getValue() : PatientCategoryEnum.IDENTIFIED.getValue() : "")
      .patientTypeEnumKey(patientRegInfo.getPatientTypeEnumKey())
      .patientRegId(patientRegInfo.getPatientRegId())
      .patientName(patientRegInfo.getPatientName())
      .genderName(patientRegInfo.getGenderName())
      .phoneNumber(patientRegInfo.getPhoneNumber())
      .age(getAge(getDate(patientRegInfo.getDob().toString()), today(), AGE_SHORT_FORMATTER))
      .patientType(patientRegInfo.getPatientTypeEnumValue())
      .privilegedPatientApproved(patientRegInfo.getPrivilegedPatientApproved())
      .build();
  }


  public static List<EmergencyPatientRegInfoReportDto> toEmergencyPatientRegInfoReportDtoList(List<PatientRegInfo> patientRegInfoList) {
    return patientRegInfoList.stream()
      .map(itm -> toEmergencyPatientRegInfoReportDto(itm))
      .collect(Collectors.toList());
  }
}
