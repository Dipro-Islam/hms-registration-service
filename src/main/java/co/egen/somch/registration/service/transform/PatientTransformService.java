package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.dto.registration_service.PatientAccountRequestDto;
import co.egen.somch.registration.entity.PatientAccount;

public class PatientTransformService {
	
	public static PatientAccountDto mapPatientDto(PatientAccount patientAccount, PatientAccountDto patientAccountDto){
		return patientAccountDto
				.setId(patientAccount.getId())
				.setEmail(patientAccount.getEmail())
				.setRegistrationTypeEnumKey(patientAccount.getRegistrationTypeEnumKey())
				.setMobile(patientAccount.getMobile())
				.setOsType(patientAccount.getOsType());
	}
	
	public static PatientAccount mapPatient(PatientAccount patientAccount, PatientAccountRequestDto patientAccountRequestDto){
		return patientAccount
				.setEmail(patientAccountRequestDto.getEmail())
				.setMobile(patientAccountRequestDto.getMobile())
				.setRegistrationTypeEnumKey(patientAccountRequestDto.getRegistrationTypeEnumKey())
				.setOsType(patientAccountRequestDto.getOsType())
				.setPassword(patientAccountRequestDto.getPassword());
	}

	public static PatientAccountDto mapPatientAccountDto(PatientAccountRequestDto patientAccountRequestDto){
		PatientAccountDto patientAccountDto = new PatientAccountDto();
		return patientAccountDto
				.setId(patientAccountRequestDto.getId())
				.setEmail(patientAccountRequestDto.getEmail())
				.setMobile(patientAccountRequestDto.getMobile())
				.setRegistrationTypeEnumKey(patientAccountRequestDto.getRegistrationTypeEnumKey())
				.setPatientRegInfoId(patientAccountRequestDto.getPatientRegInfoId())
				.setPatientName(patientAccountRequestDto.getPatientName())
				.setOtp(patientAccountRequestDto.getOtp())
				.setDob(patientAccountRequestDto.getDob())
				.setGenderId(patientAccountRequestDto.getGenderId())
				.setGenderName(patientAccountRequestDto.getGenderName())
				.setOsType(patientAccountRequestDto.getOsType())
//				.setIsExist(patientAccountRequestDto.getIsExist())
				.setPatientTypeEnumKey(patientAccountRequestDto.getPatientTypeEnumKey())
				.setPatientRelationTypeEnumKey(patientAccountRequestDto.getPatientRelationTypeEnumKey());
	}
}
