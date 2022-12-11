package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.PatientRegInfoAccountUpdateDto;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.controller.request_dto.PatientRelationshipRequestDto;
import co.egen.somch.registration.controller.request_dto.PrivilegeStatusRequest;
import co.egen.somch.registration.service.PatientRegInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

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
    try {
      return responseFactory.saveResponse("patient registration successful",
              patientRegInfoService.savePatientRegInfoByPatientAccount(patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save patient registration {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/by-patient")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> updateRegistrationByPatient(
          @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
    try {
      //patientRegInfoService.updateRegistration(id, patientRegInfoDto);
      return responseFactory.updateResponse(
              "updated successfully",
              patientRegInfoService.updateRegistrationByPatient(patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in update patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PutMapping("/update-relationship/by-patient")
  public ResponseEntity<ApiResponse<Boolean>> updateRelationshipByPatient(
          @Valid @RequestBody List<PatientRelationshipRequestDto> patientRelationshipRequestDtoList) {

    return responseFactory.updateResponse( "updated successfully",
            patientRegInfoService.updateRelationshipByPatient(patientRelationshipRequestDtoList));
  }

  @PostMapping("/patient/search")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationForPatient(
          @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoForPatient(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }


  @GetMapping("/patient/registrationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getRegistrationTypeEnumListForPatient() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getRegistrationTypeEnumList());
    } catch (Exception e) {
      log.error("Error in registrationTypeList enum {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @GetMapping("/patient/patientRelationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientRelationTypeEnumListForPatient() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getPatientRelationTypeEnumList());
    } catch (Exception e) {
      log.error("Error in patientRelationTypeList enum {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/patient/patientTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientTypeEnumListForPatient() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getPatientTypeEnumList());
    } catch (Exception e) {
      log.error("Error in PatientTypeEnumList enum {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
