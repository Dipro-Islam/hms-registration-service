package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.PatientDto;
import co.egen.somch.registration.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/patient", produces = {"application/json"})
@Slf4j
public class PatientController {
    
    private final PatientService patientService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public PatientController(
        PatientService patientService,
        ApiResponseEntityFactory responseFactory) {
        this.patientService = patientService;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientDto>> save(@Valid @RequestBody PatientDto patientDto) {
        try {
            return responseFactory.saveResponse("patient save success", patientService.savePatient(patientDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
