package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.PatientAccountDto;
import co.egen.somch.registration.service.PatientAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/patient-account", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PatientAccountController {
    
    private final PatientAccountService patientAccountService;
    private final ApiResponseEntityFactory responseFactory;
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> save(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            return responseFactory.saveResponse("patient account save success", patientAccountService.savePatient(patientAccountDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/login")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> login(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            return responseFactory.saveResponse("login successful", patientAccountService
                .login(patientAccountDto.getEmail(), patientAccountDto.getPassword()));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/is-exist")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> isPatientAccount(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            return responseFactory.saveResponse("patient account exists", patientAccountService
                .isPatientAccount(patientAccountDto.getMobile()));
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
