package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.PatientRegDocDto;
import co.egen.somch.registration.entity.PatientRegDoc;

public class PatientRegDocTransformService {
	
	public static PatientRegDocDto mapPatientRegDocDto(
		PatientRegDoc patientRegDoc, PatientRegDocDto patientRegDocDto) {
		
		return patientRegDocDto
			.setId(patientRegDoc.getId())
			.setName(patientRegDoc.getName())
			.setFileId(patientRegDoc.getFileId())
			.setPatientRegInfoId(patientRegDoc.getPatientRegInfoId());
	}
	
	public static PatientRegDoc mapPatientRegDoc(
		PatientRegDoc patientRegDoc, PatientRegDocDto patientRegDocDto) {
		
		return patientRegDoc
			.setId(patientRegDocDto.getId())
			.setName(patientRegDocDto.getName())
			.setFileId(patientRegDocDto.getFileId())
			.setPatientRegInfoId(patientRegDocDto.getPatientRegInfoId());
	}
	
}
