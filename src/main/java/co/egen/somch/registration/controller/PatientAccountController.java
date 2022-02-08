package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.PatientAccountDto;
import co.egen.somch.registration.service.PatientAccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/patient", produces = {"application/json"})
@Slf4j
public class PatientAccountController {
    
    private final PatientAccountService patientAccountService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public PatientAccountController(
        PatientAccountService patientAccountService,
        ApiResponseEntityFactory responseFactory) {
        this.patientAccountService = patientAccountService;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> save(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            return responseFactory.saveResponse("patient save success", patientAccountService.savePatient(patientAccountDto));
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
