package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.registration.entity.PatientAccount;

public class PatientTransformService {
	
	public static PatientAccountDto mapPatientDto(PatientAccount patientAccount, PatientAccountDto patientAccountDto){
		return patientAccountDto
				.setId(patientAccount.getId())
				.setEmail(patientAccount.getEmail())
				.setRegistrationTypeEnumKey(patientAccount.getRegistrationTypeEnumKey())
				.setMobile(patientAccount.getMobile())
				.setOsType(patientAccount.getOsType())
				.setPassword("*****");
	}
	
	public static PatientAccount mapPatient(PatientAccount patientAccount, PatientAccountDto patientAccountDto){
		return patientAccount
				.setId(patientAccountDto.getId())
				.setEmail(patientAccountDto.getEmail())
				.setMobile(patientAccountDto.getMobile())
				.setRegistrationTypeEnumKey(patientAccountDto.getRegistrationTypeEnumKey())
				.setOsType(patientAccountDto.getOsType())
				.setPassword(patientAccountDto.getPassword());
	}
}
