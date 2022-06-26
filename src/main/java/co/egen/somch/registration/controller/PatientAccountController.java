package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.PatientAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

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
            log.error("Error in patient account save {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.saveResponse("get patient account", patientAccountService.getPatientAccountById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in retrieve patient account {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/login")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> login(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(Objects.nonNull(patientAccountService.login(patientAccountDto))) {
                return responseFactory.saveResponse("login successful", patientAccountService.login(patientAccountDto));
            } else {
                return responseFactory.notFound("login unsuccessful");
            }
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in login {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/is-exist")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> isPatientAccount(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.isPatientAccount(patientAccountDto)) {
                return responseFactory.saveResponse("patient account exists", true);
            } else {
                return responseFactory.notFound("patient account does not exist");
            }
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient account exists {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/send-otp")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> sendOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.generateOTP(patientAccountDto)) {
                return responseFactory.saveResponse("send OTP successfully", true);
            } else {
                return responseFactory.notFound("send OTP unsuccessfully");
            }
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in send OTP {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/verify-otp")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> verifyOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.verifyOTP(patientAccountDto)) {
                return responseFactory.saveResponse("verify OTP successfully", true);
            } else {
                return responseFactory.notFound("verify OTP unsuccessfully");
            }
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in verify OTP {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/update-password")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> updatePassword(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            return responseFactory.saveResponse("update password successful", patientAccountService
                .updatePassword(patientAccountDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in update password {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
