package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.PatientRegInfoAccountUpdateDto;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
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
public class PatientRegInfoController {

  private final PatientRegInfoService patientRegInfoService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> savePatientRegInfoByEmployee(
          @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
      return responseFactory.saveResponse("patient registration successful",
        patientRegInfoService.savePatientRegInfoByEmployee(patientRegInfoDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> updateRegistrationByEmployee(
          @Valid @RequestBody PatientRegInfoDto patientRegInfoDto){
      return responseFactory.updateResponse("updated successfully",
        patientRegInfoService.updateRegistrationByEmployee(patientRegInfoDto));

  }

  @PutMapping("/privilege-status")
  public ResponseEntity<ApiResponse<PrivilegeStatusRequest>> privilegeStatus(
    @RequestParam String patientId,
    @Valid @RequestBody PrivilegeStatusRequest privilegeStatusRequest) {
      return responseFactory.updateResponse("updated successfully",
        patientRegInfoService.privilegeStatus(patientId, privilegeStatusRequest));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> delete(@RequestParam("id") String id) {
    patientRegInfoService.disablePatientRegInfo(id);
    return responseFactory.deleteResponse();
  }

  @GetMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> getRegistrationById(@RequestParam("id") String id) {
    return responseFactory.getResponse(patientRegInfoService.getPatientRegInfoById(id));
  }

  @PostMapping("/findOne")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> getOnePatientRegInfo(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    return responseFactory.getResponse(patientRegInfoService.getOnePatientRegInfo(searchDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistration(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfo(searchDto));
    } else {
      return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoList(searchDto));
    }
  }

  @PostMapping("/search-with-account")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithAccount(
    @RequestBody PatientRegistrationSearchDto searchDto) {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithAccount(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithAccountList(searchDto));
      }
  }

  @PostMapping("/search-with-account-doc")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithAccountAndDoc(
    @RequestBody PatientRegistrationSearchDto searchDto) {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithAccountAndDoc(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithAccountAndDocList(searchDto));
      }
  }

  @PostMapping("/search-with-doc")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithDoc(
    @RequestBody PatientRegistrationSearchDto searchDto) {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithDoc(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithDocList(searchDto));
      }
  }

  @GetMapping("/registrationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getRegistrationTypeEnumList() {
      return responseFactory.getResponse(patientRegInfoService.getRegistrationTypeEnumList());
  }

  @GetMapping("/patientRelationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientRelationTypeEnumList() {
      return responseFactory.getResponse(patientRegInfoService.getPatientRelationTypeEnumList());
  }

  @GetMapping("/patientTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientTypeEnumList() {
      return responseFactory.getResponse(patientRegInfoService.getPatientTypeEnumList());
  }

  @PostMapping("/emergency-registered-patient-list")
  public ResponseEntity<?> printEmergencyRegisteredPatientList(@RequestBody PatientRegistrationSearchDto searchDto) {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
        .body(patientRegInfoService.printEmergencyRegisteredPatientList(searchDto));
  }
}
