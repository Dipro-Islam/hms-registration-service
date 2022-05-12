package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.PatientRegDocDto;
import co.egen.somch.registration.dto.PatientRegInfoDto;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.PatientRegDoc;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.Room;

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
