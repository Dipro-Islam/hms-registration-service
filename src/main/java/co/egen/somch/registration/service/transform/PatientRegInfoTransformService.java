package co.egen.somch.registration.service.transform;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.controller.request_dto.EmergencyDTO;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.entity.PatientRegInfo;

import java.time.LocalDate;
import java.util.Objects;

public class PatientRegInfoTransformService {

  public static EmergencyDTO emergencyDTO(PatientRegInfo patientRegInfo) {
    EmergencyDTO emergencyDTO = new EmergencyDTO();
    emergencyDTO.setId(patientRegInfo.getId());
    emergencyDTO.setPatientRegId(patientRegInfo.getPatientRegId());
    emergencyDTO.setPatientName(patientRegInfo.getPatientName());
    emergencyDTO.setDob(patientRegInfo.getDob().toString());
    emergencyDTO.setAgeInYear(patientRegInfo.getAgeInYear());
    emergencyDTO.setGenderName(patientRegInfo.getGenderName());
    emergencyDTO.setBloodGroupName(patientRegInfo.getBloodGroupName());
    emergencyDTO.setNationalId(patientRegInfo.getNationalId());
    emergencyDTO.setMaritalStatusName(patientRegInfo.getMaritalStatusName());
    emergencyDTO.setPhoneNumber(patientRegInfo.getPhoneNumber());
    emergencyDTO.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
    emergencyDTO.setPresentAddress(patientRegInfo.getPresentAddress());
    emergencyDTO.setPermanentDistrict(patientRegInfo.getPresentAddressDistrict());
    emergencyDTO.setPermanentAddress(patientRegInfo.getPermanentAddress());
    emergencyDTO.setDivision(patientRegInfo.getPermanentAddressDivision());
    emergencyDTO.setUpazila(patientRegInfo.getPermanentAddressUpazila());
    emergencyDTO.setThana(patientRegInfo.getPermanentAddressThana());
    return emergencyDTO;
  }


  public static PatientRegInfoDto mapPatientRegInfoDto(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {

    PatientRegInfoBasicDto patientRegInfoBasicDto = new PatientRegInfoBasicDto();
    patientRegInfoBasicDto.setPatientRegId(patientRegInfo.getPatientRegId());
    patientRegInfoBasicDto.setPatientName(patientRegInfo.getPatientName());
    patientRegInfoBasicDto.setDob(patientRegInfo.getDob() == null ? null :
      DateUtility.getStringFromDate(patientRegInfo.getDob(), "yyyy-MM-dd"));
    patientRegInfoBasicDto.setAgeInDay(patientRegInfo.getAgeInDay());
    patientRegInfoBasicDto.setAgeInMonth(patientRegInfo.getAgeInMonth());
    patientRegInfoBasicDto.setAgeInYear(patientRegInfo.getAgeInYear());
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
    patientRegInfoContactDto.setPresentAddressThana(patientRegInfo.getPresentAddressThana());
    patientRegInfoContactDto.setPresentAddress(patientRegInfo.getPresentAddress());
    patientRegInfoContactDto.setPresentDivisionId(patientRegInfo.getPresentDivisionId());
    patientRegInfoContactDto.setPresentDistrictId(patientRegInfo.getPresentDistrictId());
    patientRegInfoContactDto.setPresentUpazilaId(patientRegInfo.getPresentUpazilaId());
    patientRegInfoContactDto.setPresentThanaId(patientRegInfo.getPresentThanaId());

    patientRegInfoContactDto.setPermanentDivisionId(patientRegInfo.getPermanentDivisionId());
    patientRegInfoContactDto.setPermanentDistrictId(patientRegInfo.getPermanentDistrictId());
    patientRegInfoContactDto.setPermanentUpazilaId(patientRegInfo.getPermanentUpazilaId());
    patientRegInfoContactDto.setPermanentThanaId(patientRegInfo.getPermanentThanaId());
    patientRegInfoContactDto.setPermanentAddressDivision(patientRegInfo.getPermanentAddressDivision());
    patientRegInfoContactDto.setPermanentAddressDistrict(patientRegInfo.getPermanentAddressDistrict());
    patientRegInfoContactDto.setPermanentAddressUpazila(patientRegInfo.getPermanentAddressUpazila());
    patientRegInfoContactDto.setPermanentAddressThana(patientRegInfo.getPermanentAddressThana());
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


  public static PatientRegInfo mapPatientRegInfo(PatientRegInfo patientRegInfo, PatientRegInfoDto patientRegInfoDto) {

    patientRegInfo.setId(patientRegInfoDto.getId());
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())) {
      patientRegInfo.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      patientRegInfo.setDob(LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()));
      patientRegInfo.setAgeInDay(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInDay());
      patientRegInfo.setAgeInMonth(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInMonth());
      patientRegInfo.setAgeInYear(patientRegInfoDto.getPatientRegInfoBasicDto().getAgeInYear());
      patientRegInfo.setGenderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      patientRegInfo.setGenderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      patientRegInfo.setBloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId());
      patientRegInfo.setBloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName());
      patientRegInfo.setNationalId(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      patientRegInfo.setMaritalStatusId(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusId());
      patientRegInfo.setMaritalStatusName(patientRegInfoDto.getPatientRegInfoBasicDto().getMaritalStatusName());
      //patientRegInfo.setRegistrationDate(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationDate());
      patientRegInfo.setGovtIdType(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType());
      //patientRegInfo.setProfileImageFileId(patientRegInfoDto.getPatientRegInfoBasicDto().getProfileImageFileId());
      patientRegInfo.setPatientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey());
      patientRegInfo.setPatientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey().getValue());
      patientRegInfo.setRegistrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey());
      patientRegInfo.setRegistrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey().getValue());
      patientRegInfo.setPatientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey());
      patientRegInfo.setPatientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey().getValue());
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
      patientRegInfo.setPresentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana());
      patientRegInfo.setPresentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress());

      patientRegInfo.setPresentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId());
      patientRegInfo.setPresentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId());
      patientRegInfo.setPresentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId());
      patientRegInfo.setPresentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentThanaId());

      patientRegInfo.setPermanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId());
      patientRegInfo.setPermanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId());
      patientRegInfo.setPermanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId());
      patientRegInfo.setPermanentThanaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentThanaId());

      patientRegInfo.setPermanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision());
      patientRegInfo.setPermanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict());
      patientRegInfo.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
      patientRegInfo.setPermanentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressThana());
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
