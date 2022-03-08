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

        patientRegInfoBasicDto.setRegistrationDate(patientRegInfo.getRegistrationDate());
        patientRegInfoBasicDto.setProfileImageFileId(patientRegInfo.getProfileImageFileId());

        patientRegInfoBasicDto.setRegistrationTypeEnumKey(patientRegInfo.getRegistrationTypeEnumKey());
        patientRegInfoBasicDto.setRegistrationTypeEnumValue(patientRegInfo.getRegistrationTypeEnumValue() != null ? patientRegInfo.getRegistrationTypeEnumValue() : null);
        patientRegInfoBasicDto.setPatientTypeEnumKey(patientRegInfo.getPatientTypeEnumKey());
        patientRegInfoBasicDto.setPatientTypeEnumValue(patientRegInfo.getPatientTypeEnumValue() != null ? patientRegInfo.getPatientTypeEnumValue() : null);
        patientRegInfoBasicDto.setPatientRelationTypeEnumKey(patientRegInfo.getPatientRelationTypeEnumKey());
        patientRegInfoBasicDto.setPatientRelationTypeEnumValue(patientRegInfo.getPatientRelationTypeEnumValue() != null ? patientRegInfo.getPatientRelationTypeEnumValue() : null);

        PatientRegInfoOtherDto patientRegInfoOtherDto = new PatientRegInfoOtherDto();
        patientRegInfoOtherDto.setNationalityId(patientRegInfo.getNationalityId());
        patientRegInfoOtherDto.setNationalityName(patientRegInfo.getNationalityName());
        patientRegInfoOtherDto.setReligionId(patientRegInfo.getReligionId());
        patientRegInfoOtherDto.setReligionName(patientRegInfo.getReligionName());
        patientRegInfoOtherDto.setOccupation(patientRegInfo.getOccupation());
        patientRegInfoOtherDto.setIdentityMark(patientRegInfo.getIdentityMark());

        PatientRegInfoCoDto patientRegInfoCoDto = new PatientRegInfoCoDto();
        patientRegInfoCoDto.setCoName(patientRegInfo.getCoName());
        patientRegInfoCoDto.setCoRelationship(patientRegInfo.getCoRelationship());

        PatientRegInfoContactDto patientRegInfoContactDto = new PatientRegInfoContactDto();
        patientRegInfoContactDto.setPhoneNumber(patientRegInfo.getPhoneNumber());
        patientRegInfoContactDto.setEmail(patientRegInfo.getEmail());
        patientRegInfoContactDto.setPassportNumber(patientRegInfo.getPassportNumber());
        patientRegInfoContactDto.setPresentAddressDivision(patientRegInfo.getPresentAddressDivision());
        patientRegInfoContactDto.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
        patientRegInfoContactDto.setPresentAddressUpazila(patientRegInfo.getPresentAddressUpazila());
        patientRegInfoContactDto.setPresentAddressThana(patientRegInfo.getPresentAddressThana());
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
        patientRegInfoContactDto.setPermanentAddressThana(patientRegInfo.getPermanentAddressThana());
        patientRegInfoContactDto.setPermanentAddress(patientRegInfo.getPermanentAddress());

        PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto = new PatientRegInfoEmergencyContactDto();
        patientRegInfoEmergencyContactDto.setContactName(patientRegInfo.getEmergencyContractName());
        patientRegInfoEmergencyContactDto.setPhoneNumber(patientRegInfo.getEmergencyContractPhoneNumber());
        patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumKey(patientRegInfo.getEmergencyContractRelationshipEnumKey());
        patientRegInfoEmergencyContactDto.setEmergencyContractRelationshipEnumValue(patientRegInfo.getEmergencyContractRelationshipEnumValue());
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
            patientRegInfo.setRegistrationDate(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationDate());

            patientRegInfo.setPatientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey());
            patientRegInfo.setPatientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue());
            patientRegInfo.setRegistrationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumKey());
            patientRegInfo.setRegistrationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getRegistrationTypeEnumValue());
            patientRegInfo.setPatientRelationTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey());
            patientRegInfo.setPatientRelationTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumValue());

            if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoOtherDto())) {
                patientRegInfo.setNationalityName(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityId());
                patientRegInfo.setNationalityName(patientRegInfoDto.getPatientRegInfoOtherDto().getNationalityName());
                patientRegInfo.setReligionName(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionId());
                patientRegInfo.setIdentityMark(patientRegInfoDto.getPatientRegInfoOtherDto().getReligionName());
                patientRegInfo.setOccupation(patientRegInfoDto.getPatientRegInfoOtherDto().getOccupation());
                patientRegInfo.setOccupation(patientRegInfoDto.getPatientRegInfoOtherDto().getIdentityMark());
            }

            if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoCoDto())) {
                patientRegInfo.setCoName(patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
                patientRegInfo.setCoRelationship(patientRegInfoDto.getPatientRegInfoCoDto().getCoRelationship());
            }

            if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoContactDto())) {
                patientRegInfo.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
                patientRegInfo.setEmail(patientRegInfoDto.getPatientRegInfoContactDto().getEmail());
                patientRegInfo.setPassportNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPassportNumber());

                patientRegInfo.setPresentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDivision());
                patientRegInfo.setPresentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressDistrict());
                patientRegInfo.setPresentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDivisionId());
                patientRegInfo.setPresentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentDistrictId());
                patientRegInfo.setPresentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPresentUpazilaId());
                patientRegInfo.setPresentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila());
                patientRegInfo.setPresentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressThana());
                patientRegInfo.setPresentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddressUpazila());
                patientRegInfo.setPresentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPresentAddress());

                patientRegInfo.setPermanentDivisionId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDivisionId());
                patientRegInfo.setPermanentDistrictId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentDistrictId());
                patientRegInfo.setPermanentUpazilaId(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentUpazilaId());
                patientRegInfo.setPermanentAddressDivision(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDivision());
                patientRegInfo.setPermanentAddressDistrict(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressDistrict());
                patientRegInfo.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
                patientRegInfo.setPermanentAddressThana(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressThana());
                patientRegInfo.setPermanentAddressUpazila(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddressUpazila());
                patientRegInfo.setPermanentAddress(patientRegInfoDto.getPatientRegInfoContactDto().getPermanentAddress());
            }
            if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoEmergencyContactDto())) {
                patientRegInfo.setEmergencyContractName(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getContactName());
                patientRegInfo.setEmergencyContractPhoneNumber(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getPhoneNumber());
                //patientRegInfo.setEmergencyContractRelationship(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getRelationship());
                patientRegInfo.setEmergencyContractRelationshipEnumKey(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumKey());
                patientRegInfo.setEmergencyContractRelationshipEnumValue(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getEmergencyContractRelationshipEnumValue());
                patientRegInfo.setEmergencyContractAddress(patientRegInfoDto.getPatientRegInfoEmergencyContactDto().getAddress());
            }

        }
        return patientRegInfo;
    }

}
