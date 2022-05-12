package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.PatientRegDocDto;
import co.egen.somch.registration.entity.PatientRegDoc;
import co.egen.somch.registration.repository.PatientRegDocRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.PatientRegDocTransformService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegDocService {
	
	private final EntityManager entityManager;
	private final PatientRegDocRepository patientRegDocRepository;
	private final EntityValidationService entityValidationService;
	
	public PatientRegDocDto savePatientRegDoc(PatientRegDocDto patientRegDocDto) {
		PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
		patientRegDoc.setEnabled(true);
		PatientRegDoc savedPatientRegDoc = patientRegDocRepository.save(patientRegDoc);
		return PatientRegDocTransformService.mapPatientRegDocDto(savedPatientRegDoc, new PatientRegDocDto());
	}
	
	public void deletePatientRegDoc(PatientRegDocDto patientRegDocDto) {
		PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
		patientRegDoc.setEnabled(true);
		patientRegDocRepository.delete(patientRegDoc);
	}
	
	public List<PatientRegDocDto> getPatientRegDocList(PatientRegDocDto patientRegDocDto) {
		PatientRegDoc patientRegDoc = PatientRegDocTransformService.mapPatientRegDoc(new PatientRegDoc(), patientRegDocDto);
		patientRegDoc.setEnabled(true);
		return patientRegDocRepository.findAll()
			.stream()
			.map(e-> PatientRegDocTransformService.mapPatientRegDocDto(new PatientRegDoc(), patientRegDocDto))
			.collect(Collectors.toList());
	}
	
}
