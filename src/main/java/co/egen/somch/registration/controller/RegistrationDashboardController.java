package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.response.TotalRegistrationPatientTypeWiseResponse;
import co.egen.somch.registration.dto.response.TotalRegistrationResponse;
import co.egen.somch.registration.service.RegistrationDashboardService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/registration-dashboard")
@Slf4j
@AllArgsConstructor
public class RegistrationDashboardController {

  private final ApiResponseEntityFactory responseFactory;
  private final RegistrationDashboardService registrationDashboardService;

  @PostMapping("/total-registration")
  public ResponseEntity<ApiResponse<TotalRegistrationResponse>> getTotalRegistration(
      @RequestBody PatientRegistrationSearchDto searchDto) {
    return responseFactory.getResponse(registrationDashboardService.getTotalRegistration(searchDto));
  }

  @PostMapping("/patient-type/total-registration")
  public ResponseEntity<ApiResponse<List<TotalRegistrationPatientTypeWiseResponse>>> getPatientTypeWiseTotalRegistration(
      @RequestBody PatientRegistrationSearchDto searchDto) {
    return responseFactory.getResponse(registrationDashboardService.getPatientTypeWiseTotalRegistration(searchDto));
  }

}
