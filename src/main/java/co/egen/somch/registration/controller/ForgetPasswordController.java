package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.ForgetPasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.PasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.VerifyForgetPasswordRequest;
import co.egen.somch.registration.service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/forget-password", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class ForgetPasswordController {

    private final ApiResponseEntityFactory responseFactory;
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> forgetPassword(
      @Valid @RequestBody ForgetPasswordResetRequest forgetPasswordResetRequest) {
        try {
            log.info("Forget password request for email : {}", forgetPasswordResetRequest.getEmail());
            employeeService.forgetPassword(forgetPasswordResetRequest);

            return responseFactory.getResponse("Successfully Sent Request");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee password reset {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/code-verify")
    public ResponseEntity<ApiResponse<String>> codeVerify(@Valid @RequestBody VerifyForgetPasswordRequest request) {
        try {
            log.info("Verify Code for user email : {}", request.getEmail());
            employeeService.codeVerify(request);

            return responseFactory.getResponse("Password Changed Successfully");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee password reset request code verify {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<String>> passwordReset(@Valid @RequestBody PasswordResetRequest passwordResetRequest) {
        try {
            log.info("Password resent for email : {}", passwordResetRequest.getEmail());
            employeeService.passwordReset(passwordResetRequest);

            return responseFactory.getResponse("Password Changed Successfully");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee password reset {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
