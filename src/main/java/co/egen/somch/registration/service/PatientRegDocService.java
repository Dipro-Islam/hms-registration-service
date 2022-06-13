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
	

	public void deletePatientRegDoc(String patientRegDocId) {
		patientRegDocRepository.deleteById(patientRegDocId);
	}
	
}
