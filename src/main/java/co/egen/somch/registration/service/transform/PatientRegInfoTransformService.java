package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.entity.PatientRegInfo;

import java.time.LocalDate;
import java.util.Objects;

import static co.egen.somch.registration.service.transform.PatientTransformService.mapPatient;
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
    patientRegInfoContactDto.setPresentDistrictId(patientRegInfo.getPresentDistrictId());
    patientRegInfoContactDto.setPresentUpazilaId(patientRegInfo.getPresentUpazilaId());

    patientRegInfoContactDto.setPermanentDivisionId(patientRegInfo.getPermanentDivisionId());
    patientRegInfoContactDto.setPermanentDistrictId(patientRegInfo.getPermanentDistrictId());
    patientRegInfoContactDto.setPermanentUpazilaId(patientRegInfo.getPermanentUpazilaId());
    patientRegInfoContactDto.setPermanentAddressDivision(patientRegInfo.getPermanentAddressDivision());
    patientRegInfoContactDto.setPermanentAddressDistrict(patientRegInfo.getPermanentAddressDistrict());
    patientRegInfoContactDto.setPermanentAddressUpazila(patientRegInfo.getPermanentAddressUpazila());
    patientRegInfoContactDto.setPermanentAddress(patientRegInfo.getPermanentAddress());

    PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto = new PatientRegInfoEmergencyContactDto();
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
        .setEnabled(patientRegInfo.getEnabled());
  }

  public static PatientRegInfoDto mapPatientRegInfoDtoWithAccount(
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
    patientRegInfoContactDto.setPresentDistrictId(patientRegInfo.getPresentDistrictId());
    patientRegInfoContactDto.setPresentUpazilaId(patientRegInfo.getPresentUpazilaId());

    patientRegInfoContactDto.setPermanentDivisionId(patientRegInfo.getPermanentDivisionId());
    patientRegInfoContactDto.setPermanentDistrictId(patientRegInfo.getPermanentDistrictId());
    patientRegInfoContactDto.setPermanentUpazilaId(patientRegInfo.getPermanentUpazilaId());
    patientRegInfoContactDto.setPermanentAddressDivision(patientRegInfo.getPermanentAddressDivision());
    patientRegInfoContactDto.setPermanentAddressDistrict(patientRegInfo.getPermanentAddressDistrict());
    patientRegInfoContactDto.setPermanentAddressUpazila(patientRegInfo.getPermanentAddressUpazila());
    patientRegInfoContactDto.setPermanentAddress(patientRegInfo.getPermanentAddress());

    PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto = new PatientRegInfoEmergencyContactDto();
    patientRegInfoEmergencyContactDto.setContactName(patientRegInfo.getEmergencyContractName());
    patientRegInfoEmergencyContactDto.setPhoneNumber(patientRegInfo.getEmergencyContractPhoneNumber());
    patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumKey(patientRegInfo.getEmergencyContractRelationshipEnumKey());
    patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumValue(patientRegInfo.getEmergencyContractRelationshipEnumKey() != null ? patientRegInfo.getEmergencyContractRelationshipEnumKey().getValue() : null);
    patientRegInfoEmergencyContactDto.setAddress(patientRegInfo.getEmergencyContractAddress());

    PatientAccountDto patientAccountDto = new PatientAccountDto();
    if(Objects.nonNull(patientRegInfo.getPatientAccount()) && Objects.nonNull(patientRegInfo.getPatientAccount().getId())){
      mapPatientDto(patientRegInfo.getPatientAccount(), patientAccountDto);
    }
    return patientRegInfoDto
      .setId(patientRegInfo.getId())
      .setPatientRegInfoBasicDto(patientRegInfoBasicDto)
      .setPatientRegInfoOtherDto(patientRegInfoOtherDto)
      .setPatientRegInfoCoDto(patientRegInfoCoDto)
      .setPatientRegInfoContactDto(patientRegInfoContactDto)
      .setPatientRegInfoEmergencyContactDto(patientRegInfoEmergencyContactDto)
      .setEnabled(patientRegInfo.getEnabled())
      .setPatientAccountDto(Objects.nonNull(patientAccountDto.getId()) ? patientAccountDto : null)
      .setPatientAccountId(patientAccountDto.getId());
  }

  public static PatientRegInfo mapPatientRegInfo(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {

    patientRegInfo.setId(patientRegInfoDto.getId());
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
      patientRegInfo.setPatientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey().getValue());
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
      patientRegInfo.setPresentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId());
      patientRegInfo.setPresentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId());

      patientRegInfo.setPermanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId());
      patientRegInfo.setPermanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId());
      patientRegInfo.setPermanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId());

      patientRegInfo.setPermanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision());
      patientRegInfo.setPermanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict());
      patientRegInfo.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
      patientRegInfo.setPermanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoEmergencyContactDto())) {
      patientRegInfo.setEmergencyContractName(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getContactName());
      patientRegInfo.setEmergencyContractPhoneNumber(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getPhoneNumber());
      patientRegInfo.setEmergencyContractRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey());
      patientRegInfo.setEmergencyContractRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey() != null ?
          patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey().getValue() : null);
      patientRegInfo.setEmergencyContractAddress(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getAddress());
    }

    return patientRegInfo;
  }

}
