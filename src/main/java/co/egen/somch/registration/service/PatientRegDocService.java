package co.egen.somch.registration.service;

import co.egen.somch.registration.repository.PatientRegDocRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegDocService {
	
	private final EntityManager entityManager;
	private final PatientRegDocRepository patientRegDocRepository;
	private final EntityValidationService entityValidationService;

	@org.springframework.transaction.annotation.Transactional
	public void deletePatientRegDoc(String patientRegDocId) {
		patientRegDocRepository.deleteById(patientRegDocId);
	}
	
}
