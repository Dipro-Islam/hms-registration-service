package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.controller.request_dto.PatientRelationshipRequestDto;
import co.egen.somch.registration.service.PatientRegInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/patient-reg-info")
@Slf4j
@AllArgsConstructor
public class PatientRegInfoForPatientController extends BadRequestHandler {

  private final PatientRegInfoService patientRegInfoService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping("/by-patient")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> saveRegistrationByPatientAccount(
          @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
      return responseFactory.saveResponse("patient registration successful",
              patientRegInfoService.savePatientRegInfoByPatientAccount(patientRegInfoDto));
  }

  @PutMapping("/by-patient")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> updateRegistrationByPatient(
          @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
      return responseFactory.updateResponse("updated successfully",
              patientRegInfoService.updateRegistrationByPatient(patientRegInfoDto));
  }

  @PutMapping("/update-relationship/by-patient")
  public ResponseEntity<ApiResponse<Boolean>> updateRelationshipByPatient(
          @Valid @RequestBody List<PatientRelationshipRequestDto> patientRelationshipRequestDtoList) {
    return responseFactory.updateResponse( "updated successfully",
            patientRegInfoService.updateRelationshipByPatient(patientRelationshipRequestDtoList));
  }

  @PostMapping("/patient/search")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationForPatient() {
      return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoForPatient());

  }

  @GetMapping("/patient/registrationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getRegistrationTypeEnumListForPatient() {
      return responseFactory.getResponse(patientRegInfoService.getRegistrationTypeEnumList());
  }

  @GetMapping("/patient/patientRelationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientRelationTypeEnumListForPatient() {
      return responseFactory.getResponse(patientRegInfoService.getPatientRelationTypeEnumList());
  }

  @GetMapping("/patient/patientTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientTypeEnumListForPatient() {
      return responseFactory.getResponse(patientRegInfoService.getPatientTypeEnumList());
  }

}
