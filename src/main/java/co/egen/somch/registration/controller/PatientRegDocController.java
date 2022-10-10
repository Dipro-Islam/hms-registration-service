package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.PatientRegDocService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/patient-reg-doc", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class PatientRegDocController {
	
	private final PatientRegDocService patientRegDocService;
	private final ApiResponseEntityFactory responseFactory;
	
	@DeleteMapping("/{patientRegDocId}")
	//@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<ApiResponse<Object>> delete(
		@PathVariable String patientRegDocId) {
		
		try {
			patientRegDocService.deletePatientRegDoc(patientRegDocId);
			return responseFactory.deleteResponse("PatientRegInfoDto deleted successful");
			
		} catch (NotFoundException e) {
			log.error("{}", e.getMessage());
			return responseFactory.notFound(e.getMessage());
		} catch (Exception e) {
			log.error("Error in save patient registration {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}
}
