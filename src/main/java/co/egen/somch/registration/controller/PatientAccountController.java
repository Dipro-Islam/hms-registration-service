package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.dto.registration_service.PatientAccountRequestDto;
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
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<PatientAccountDto>> save(@Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        try {
            return responseFactory.saveResponse("patient account save success", patientAccountService.savePatient(patientAccountRequestDto));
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
            return responseFactory.getResponse(patientAccountService.getPatientAccountById(id));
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
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<PatientAccountDto>> login(@Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        try {
            PatientAccountDto patientAccountDto = patientAccountService.login(patientAccountRequestDto);
            if(Objects.nonNull(patientAccountDto)) {
                return responseFactory.getResponse(patientAccountDto);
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
    @PreAuthorize("permitAll") // why it is permit all
    public ResponseEntity<ApiResponse<Boolean>> isPatientAccount(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.isPatientAccount(patientAccountDto)) {
                return responseFactory.getResponse(true);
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
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<Boolean>> sendOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.sendOTP(patientAccountDto)) {
                return responseFactory.getResponse(true, "send OTP successfully");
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
    @PreAuthorize("permitAll")
    public ResponseEntity<ApiResponse<Boolean>> verifyOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        try {
            if(patientAccountService.verifyOTP(patientAccountDto)) {
                return responseFactory.getResponse( true, "verify OTP successfully");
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
    public ResponseEntity<ApiResponse<PatientAccountDto>> updatePassword(@Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        try {
            return responseFactory.updateResponse("update password successful", patientAccountService
                .updatePassword(patientAccountRequestDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in update password {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/search-patient-reg-info")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> getPatientRegInfoByCurrentPatientAccount(@RequestParam("id") String patientAccountId) {
        try {
            // todo remove id param , replace by current patient
            return responseFactory.getResponse(patientAccountService.getPatientRegInfoByCurrentPatientAccount(patientAccountId));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in retrieve patient account {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/reset-password")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientAccountDto>> resetPassword(@Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        try {
            return responseFactory.updateResponse("reset password successful", patientAccountService
                .resetPassword(patientAccountRequestDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in reset password {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
