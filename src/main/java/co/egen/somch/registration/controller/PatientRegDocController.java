package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.PatientRegDocService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/patient-reg-doc", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class PatientRegDocController {
	
	private final PatientRegDocService patientRegDocService;
	private final ApiResponseEntityFactory responseFactory;
	
	@DeleteMapping()
	public ResponseEntity<ApiResponse<Object>> delete(
		@RequestParam String patientRegDocId) {
			patientRegDocService.deletePatientRegDoc(patientRegDocId);
			return responseFactory.deleteResponse("PatientRegInfoDto deleted successful");
	}
}
