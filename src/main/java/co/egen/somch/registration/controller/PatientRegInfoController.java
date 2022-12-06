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
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> save(
      @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
    try {
      return responseFactory.saveResponse("patient registration successful",
                                          patientRegInfoService.savePatientRegInfo(patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save patient registration {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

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

  @PutMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> update(
      @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
    try {
      //patientRegInfoService.updateRegistration(id, patientRegInfoDto);
      return responseFactory.updateResponse(
          "updated successfully",
          patientRegInfoService.updateRegistration(patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in update patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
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

  @PutMapping("/privilege-status")
  public ResponseEntity<ApiResponse<PrivilegeStatusRequest>> privilegeStatus(
      @RequestParam String patientId,
      @Valid @RequestBody PrivilegeStatusRequest privilegeStatusRequest) {
    try {
      return responseFactory.updateResponse("updated successfully",
          patientRegInfoService.privilegeStatus(patientId, privilegeStatusRequest));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in update patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @DeleteMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> delete(@RequestParam("id") String id) {
    try {
      patientRegInfoService.disablePatientRegInfo(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in Lookup {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @GetMapping()
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> getRegistrationById(
    @RequestParam("id") String id) {
    try {
      return responseFactory.getResponse(patientRegInfoService.getPatientRegInfoById(id));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PostMapping("/findOne")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> getOnePatientRegInfo(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      return responseFactory.getResponse(patientRegInfoService.getOnePatientRegInfo(searchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistration(
      @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfo(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoList(searchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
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

  @PostMapping("/search-with-account")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithAccount(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithAccount(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithAccountList(searchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PostMapping("/search-with-account-doc")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithAccountAndDoc(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithAccountAndDoc(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithAccountAndDocList(searchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PostMapping("/search-with-doc")
  public ResponseEntity<ApiResponse<Page<PatientRegInfoDto>>> searchRegistrationWithDoc(
    @RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientRegInfoService.searchPatientRegInfoWithDoc(searchDto));
      } else {
        return responseFactory.getResponse(patientRegInfoService.getAllPatientRegInfoWithDocList(searchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @GetMapping("/registrationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getRegistrationTypeEnumList() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getRegistrationTypeEnumList());
    } catch (Exception e) {
      log.error("Error in registrationTypeList enum {}", e.getMessage());
      return responseFactory.errorResponse("Error");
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
  
  @GetMapping("/patientRelationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientRelationTypeEnumList() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getPatientRelationTypeEnumList());
    } catch (Exception e) {
      log.error("Error in patientRelationTypeList enum {}", e.getMessage());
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
  
  @GetMapping("/patientTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientTypeEnumList() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getPatientTypeEnumList());
    } catch (Exception e) {
      log.error("Error in PatientTypeEnumList enum {}", e.getMessage());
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
  
  @PostMapping("/profile-image")
  public ResponseEntity<ApiResponse<FileInfoDto>> savePatientProfileImage(@RequestPart(value = "file") MultipartFile file) {
    try {
      ResponseEntity<ApiResponse<FileInfoDto>> t= patientRegInfoService.savePatientProfileImage(file);
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
    } catch (Exception e) {
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @GetMapping(value = "/profile-image", produces = "application/octet-stream")
  public ResponseEntity<?> getPatientProfileImage(@RequestParam String id) {
    try {
      final HttpHeaders headers = new HttpHeaders();
      headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
      headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
      byte[] file = this.patientRegInfoService.getPatientProfileImage(id);
      return ResponseEntity.ok()
          .headers(headers)
          .contentLength(file.length)
          .contentType(MediaType.APPLICATION_OCTET_STREAM)
          .body(file);
    } catch (Exception e) {
      e.printStackTrace();
      return responseFactory.errorResponse();
    }
  }
  
  @PostMapping("/registration-doc")
  public ResponseEntity<ApiResponse<FileInfoDto>> saveRegistrationDoc(@RequestPart(value = "file") MultipartFile file) {
    try {
      ResponseEntity<ApiResponse<FileInfoDto>> t= patientRegInfoService.saveRegistrationDoc(file);
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
    } catch (Exception e) {
      log.error("Error in saveRegistrationDoc {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @GetMapping(value = "/registration-doc", produces = "application/octet-stream")
  public ResponseEntity<?> getRegistrationDoc(@RequestParam String id) {
    try {
      final HttpHeaders headers = new HttpHeaders();
      headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
      headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
      byte[] file = this.patientRegInfoService.getRegistrationDoc(id);
      return ResponseEntity.ok()
          .headers(headers)
          .contentLength(file.length)
          .contentType(MediaType.APPLICATION_OCTET_STREAM)
          .body(file);
    } catch (Exception e) {
      e.printStackTrace();
      return responseFactory.errorResponse();
    }
  }
  
  /*@GetMapping("/download-id-card-pos")
  public ResponseEntity<?> getRegistrationSlip(@RequestParam String id) {
    System.out.println("download-id-card-pos"+id);
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
          .body(patientRegInfoService.generateRegistrationSlip(id));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }*/
  
  @GetMapping("/download-id-card")
  public ResponseEntity<?> getPatientIdCard(@RequestParam String id) {
    System.out.println("download-id-card"+id);
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers).body(patientRegInfoService.generatePatientIdCard(id));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      log.error("Error in patient id card {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
  
  @GetMapping("/download-id-card-laser")
  public ResponseEntity<?> getPatientIdCardLedger(@RequestParam (name = "patientId") String patientId) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
              .body(patientRegInfoService.generatePatientIdCardLedger(patientId));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in PatientRegInfoController::getPatientIdCardLedger {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PutMapping("update-patient-reg-info-account")
  public ResponseEntity<ApiResponse<List<PatientRegInfoDto>>> updatePatientRegInfoAccount(
      @Valid @RequestBody PatientRegInfoAccountUpdateDto patientRegInfoAccountUpdateDto) {
    try {
      return responseFactory.updateResponse("patient reg info account update successful",
          patientRegInfoService.updatePatientRegInfoAccount(patientRegInfoAccountUpdateDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in patient reg info account update {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/emergency-registered-patient-list")
  public ResponseEntity<?> printEmergencyRegisteredPatientList(@RequestBody PatientRegistrationSearchDto searchDto) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);

      //todo: place the following line in .body(--) and change return type to byte[]
      patientRegInfoService.printEmergencyRegisteredPatientList(searchDto);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
          .body(null);
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in PatientRegInfoController::printEmergencyRegisteredPatientList [{}]", e.getMessage());
      return responseFactory.errorResponse();
    }
  }
}
