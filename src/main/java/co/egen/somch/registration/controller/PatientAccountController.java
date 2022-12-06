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
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-account")
@RequiredArgsConstructor
@Slf4j
public class PatientAccountController {

    private final PatientAccountService patientAccountService;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    public ResponseEntity<ApiResponse<PatientAccountDto>> save(
      @Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        try {
            return responseFactory.saveResponse("patient account save success",
              patientAccountService.savePatient(patientAccountRequestDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient account save {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<PatientAccountDto>> getById(@RequestParam("id") String id) {
        return responseFactory.getResponse(patientAccountService.getPatientAccountById(id));
    }

    @PostMapping("/is-exist")
    public ResponseEntity<ApiResponse<Boolean>> isPatientAccount(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        if(patientAccountService.isPatientAccount(patientAccountDto)) {
            return responseFactory.getResponse(true);
        } else {
            return responseFactory.notFound("patient account does not exist");
        }
    }

    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse<Boolean>> sendOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        if(patientAccountService.sendOTP(patientAccountDto)) {
            return responseFactory.getResponse(true, "send OTP successfully");
        } else {
            return responseFactory.notFound("send OTP unsuccessfully");
        }

    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<Boolean>> verifyOTP(@Valid @RequestBody PatientAccountDto patientAccountDto) {
        if(patientAccountService.verifyOTP(patientAccountDto)) {
            return responseFactory.getResponse( true, "verify OTP successfully");
        } else {
            return responseFactory.notFound("verify OTP unsuccessfully");
        }
    }

    @PostMapping("/forget-password-update")
    public ResponseEntity<ApiResponse<PatientAccountDto>> forgetPasswordUpdate(
      @Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {
        return responseFactory.updateResponse("reset password successful", patientAccountService
          .forgetPasswordUpdate(patientAccountRequestDto));

    }

    @PostMapping("/update-password")
    public ResponseEntity<ApiResponse<PatientAccountDto>> updatePassword(
      @Valid @RequestBody PatientAccountRequestDto patientAccountRequestDto) {

        return responseFactory.updateResponse("update password successful", patientAccountService
          .updatePassword(patientAccountRequestDto));
    }

}
