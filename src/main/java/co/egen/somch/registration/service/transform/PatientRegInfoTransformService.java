package co.egen.somch.registration.service.transform;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.dto.search.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientRegInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.util.Objects;

public class PatientRegInfoTransformService {
	
	public static EmergencyDTO emergencyDTO(PatientRegInfo patientRegInfo) {
		EmergencyDTO emergencyDTO = new EmergencyDTO();
		emergencyDTO.setId(patientRegInfo.getId());
		emergencyDTO.setPatientRegId(patientRegInfo.getPatientRegId());
		emergencyDTO.setPatientName(patientRegInfo.getPatientName());
		emergencyDTO.setDob(patientRegInfo.getDob().toString());
		emergencyDTO.setAge(patientRegInfo.getAge());
		emergencyDTO.setGenderName(patientRegInfo.getGenderName());
		emergencyDTO.setBloodGroupName(patientRegInfo.getBloodGroupName());
		emergencyDTO.setNationalId(patientRegInfo.getNationalId());
		emergencyDTO.setMaritalStatusName(patientRegInfo.getMaritalStatusName());
		emergencyDTO.setPhoneNumber(patientRegInfo.getPhoneNumber());
		emergencyDTO.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
		emergencyDTO.setPresentAddress(patientRegInfo.getPresentAddress());
		emergencyDTO.setPermanentDistrict(patientRegInfo.getPermanentDistrictId());
		emergencyDTO.setPermanentAddress(patientRegInfo.getPermanentAddress());
		return emergencyDTO;
	}
	
	public RegistrationDto getRegistrationDto(PatientRegInfo reg) {
		RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
		registrationBasicDto.setPatientName(reg.getPatientName());
		registrationBasicDto.setPatientUid(reg.getPatientRegId());
		registrationBasicDto.setDob(DateUtility.getStringFromDate(reg.getDob(), "yyyy-MM-dd"));
		registrationBasicDto.setAge(ObjectUtils.defaultIfNull(reg.getAge()));
		
		RegistrationOtherDto registrationOtherDto = new RegistrationOtherDto();
		registrationOtherDto.setNationality(ObjectUtils.defaultIfNull(reg.getNationalityId()));
		registrationOtherDto.setReligion(ObjectUtils.defaultIfNull(reg.getReligionId()));
		registrationOtherDto.setOccupation(ObjectUtils.defaultIfNull(reg.getOccupation()));
		registrationOtherDto.setIdentityMark(ObjectUtils.defaultIfNull(reg.getIdentityMark()));
		
		RegistrationCoDto registrationCoDto = new RegistrationCoDto();
		registrationCoDto.setCoName(reg.getCoName());
		registrationCoDto.setCoRelationship(reg.getCoRelationship());
		
		RegistrationContactDto registrationContactDto = new RegistrationContactDto();
		registrationContactDto.setPhoneNumber(ObjectUtils.defaultIfNull(reg.getPhoneNumber()));
		registrationContactDto.setEmail(ObjectUtils.defaultIfNull(reg.getEmail()));
		registrationContactDto.setPassportNumber(ObjectUtils.defaultIfNull(reg.getPassportNumber()));
		registrationContactDto.setPresentAddressDivision(ObjectUtils.defaultIfNull(reg.getPresentAddressDivision()));
		registrationContactDto.setPresentAddressDistrict(ObjectUtils.defaultIfNull(reg.getPresentAddressDistrict()));
		registrationContactDto.setPresentAddressUpazila(ObjectUtils.defaultIfNull(reg.getPresentAddressUpazila()));
		registrationContactDto.setPresentAddressThana(ObjectUtils.defaultIfNull(reg.getPresentAddressThana()));
		registrationContactDto.setPresentAddress(ObjectUtils.defaultIfNull(reg.getPresentAddress()));
		registrationContactDto.setPresentDivisionId(ObjectUtils.defaultIfNull(reg.getPresentDivisionId()));
		registrationContactDto.setPresentDistrictId(ObjectUtils.defaultIfNull(reg.getPresentDistrictId()));
		registrationContactDto.setPresentUpazilaId(ObjectUtils.defaultIfNull(reg.getPresentUpazilaId()));
		
		registrationContactDto.setPermanentDivisionId(ObjectUtils.defaultIfNull(reg.getPermanentDivisionId()));
		registrationContactDto.setPermanentDistrictId(ObjectUtils.defaultIfNull(reg.getPermanentDistrictId()));
		registrationContactDto.setPermanentUpazilaId(ObjectUtils.defaultIfNull(reg.getPermanentUpazilaId()));
		registrationContactDto.setPermanentAddressDivision(ObjectUtils.defaultIfNull(reg.getPermanentAddressDivision()));
		registrationContactDto.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(reg.getPermanentAddressDistrict()));
		registrationContactDto.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(reg.getPermanentAddressUpazila()));
		registrationContactDto.setPermanentAddressThana(ObjectUtils.defaultIfNull(reg.getPermanentAddressThana()));
		registrationContactDto.setPermanentAddress(ObjectUtils.defaultIfNull(reg.getPermanentAddress()));
		
		RegistrationEmergencyContactDto registrationEmergencyContactDto = new RegistrationEmergencyContactDto();
		registrationEmergencyContactDto.setContactName(ObjectUtils.defaultIfNull(reg.getEmergencyContractName()));
		registrationEmergencyContactDto.setPhoneNumber(ObjectUtils.defaultIfNull(reg.getEmergencyContractPhoneNumber()));
		registrationEmergencyContactDto.setRelationship(ObjectUtils.defaultIfNull(reg.getEmergencyContractRelationship()));
		registrationEmergencyContactDto.setAddress(ObjectUtils.defaultIfNull(reg.getEmergencyContractAddress()));
		
		return RegistrationDto.builder()
			.id(reg.getId())
			.registrationBasicDto(registrationBasicDto)
			.registrationOtherDto(registrationOtherDto)
			.registrationCoDto(registrationCoDto)
			.registrationContactDto(registrationContactDto)
			.registrationEmergencyContactDto(registrationEmergencyContactDto)
			.build();
	}
	
	
	public static PatientRegInfo mapPatientRegInfo(PatientRegInfo patientRegInfo, RegistrationDto registrationDto) {
		
		if (Objects.nonNull(registrationDto.getRegistrationBasicDto())) {
			patientRegInfo.setPatientName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getPatientName()));
			patientRegInfo.setPatientRegId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getPatientUid()));
			patientRegInfo.setDob(ObjectUtils.defaultIfNull(
				LocalDate.parse(registrationDto.getRegistrationBasicDto().getDob())));
			patientRegInfo.setAge(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getAge()));
			patientRegInfo.setGenderId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getGenderId()));
			patientRegInfo.setGenderName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getGenderName()));
			patientRegInfo.setBloodGroupName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getBloodGroup()));
			patientRegInfo.setNationalId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getNationalId()));
			patientRegInfo.setMaritalStatusName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationBasicDto().getMaritalStatus()));
			patientRegInfo.setRegistrationDate(Objects.requireNonNullElse(
				registrationDto.getRegistrationBasicDto().getRegistrationDate(), LocalDate.now()));
		}
		
		if (Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
			patientRegInfo.setNationalityName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationOtherDto().getNationality()));
			patientRegInfo.setReligionName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationOtherDto().getReligion()));
			patientRegInfo.setIdentityMark(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationOtherDto().getIdentityMark()));
			patientRegInfo.setOccupation(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationOtherDto().getOccupation()));
		}
		
		if (Objects.nonNull(registrationDto.getRegistrationCoDto())) {
			patientRegInfo.setCoName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationCoDto().getCoName()));
			patientRegInfo.setCoRelationship(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationCoDto().getCoRelationship()));
		}
		
		if (Objects.nonNull(registrationDto.getRegistrationContactDto())) {
			patientRegInfo.setPhoneNumber(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPhoneNumber()));
			patientRegInfo.setEmail(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getEmail()));
			patientRegInfo.setPassportNumber(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPassportNumber()));
			
			patientRegInfo.setPresentAddressDivision(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddressDivision()));
			patientRegInfo.setPresentAddressDistrict(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddressDistrict()));
			patientRegInfo.setPresentDivisionId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentDivisionId()));
			patientRegInfo.setPresentDistrictId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentDistrictId()));
			patientRegInfo.setPresentUpazilaId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentUpazilaId()));
			patientRegInfo.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
			patientRegInfo.setPresentAddressThana(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddressThana()));
			patientRegInfo.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
			patientRegInfo.setPresentAddress(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPresentAddress()));
			
			patientRegInfo.setPermanentDivisionId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentDivisionId()));
			patientRegInfo.setPermanentDistrictId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentDistrictId()));
			patientRegInfo.setPermanentUpazilaId(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentUpazilaId()));
			patientRegInfo.setPermanentAddressDivision(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddressDivision()));
			patientRegInfo.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddressDistrict()));
			patientRegInfo.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
			patientRegInfo.setPermanentAddressThana(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddressThana()));
			patientRegInfo.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
			patientRegInfo.setPermanentAddress(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationContactDto().getPermanentAddress()));
		}
		if (Objects.nonNull(registrationDto.getRegistrationEmergencyContactDto())) {
			patientRegInfo.setEmergencyContractName(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationEmergencyContactDto().getContactName()));
			patientRegInfo.setEmergencyContractPhoneNumber(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationEmergencyContactDto().getPhoneNumber()));
			patientRegInfo.setEmergencyContractRelationship(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationEmergencyContactDto().getRelationship()));
			patientRegInfo.setEmergencyContractAddress(ObjectUtils.defaultIfNull(
				registrationDto.getRegistrationEmergencyContactDto().getAddress()));
		}
		return patientRegInfo;
	}
	
	
	
}
