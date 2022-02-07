package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.PatientDto;
import co.egen.somch.registration.entity.Patient;

public class PatientTransformService {
	
	public static PatientDto mapPatientDto(Patient patient, PatientDto patientDto){
		return patientDto
			.setId(patient.getId())
			.setEmail(patient.getEmail())
			.setMobile(patient.getMobile());
	}
	
	public static Patient mapPatient(Patient patient, PatientDto patientDto){
		return patient
			.setId(patientDto.getId())
			.setEmail(patientDto.getEmail())
			.setMobile(patientDto.getMobile())
			.setPassword(patientDto.getPassword());
	}
}
