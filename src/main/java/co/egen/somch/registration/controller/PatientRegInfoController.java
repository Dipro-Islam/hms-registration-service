package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmergencyDTO;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.EnumDto;
import co.egen.somch.registration.dto.LookupEnumDto;
import co.egen.somch.registration.dto.PatientRegInfoDto;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.service.PatientRegInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/patient-reg-info", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class PatientRegInfoController {

  private final PatientRegInfoService patientRegInfoService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> save(
    @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
    try {
      return responseFactory.saveResponse("patient registration successful",
        patientRegInfoService.saveRegistration(patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save patient registration {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/profile-image")
  @PreAuthorize("hasRole('ROLE_FILE_UPLOAD')")
  public ResponseEntity<?> saveProfileImage(@RequestPart(value = "file") MultipartFile file) {
    try {
      return responseFactory.getResponse(patientRegInfoService.saveProfileImage(file));
    } catch (Exception e) {
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PostMapping("/emergency-registration")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<?> saveEmergencyPatientRegInfo(@RequestBody EmergencyDTO emergencyDTO) {
    try {
      PatientRegInfo patientRegInfo = patientRegInfoService.saveEmergencyPatientRegInfo(emergencyDTO);
      return responseFactory.saveResponse("Emergency patient registration successfully", patientRegInfo);
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in saving emergency registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> update(
    @PathVariable String id,
    @Valid @RequestBody PatientRegInfoDto patientRegInfoDto) {
    try {
      patientRegInfoService.updateRegistration(id, patientRegInfoDto);
      return responseFactory.updateResponse(
        "updated successfully",
        patientRegInfoService.updateRegistration(id, patientRegInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in update patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> delete(@PathVariable("id") String id) {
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

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PatientRegInfoDto>> getRegistration(@PathVariable("id") String id) {
    try {
      PatientRegInfoDto patientRegInfoDto = patientRegInfoService.getPatientRegInfo(id);
      return responseFactory.getResponse(patientRegInfoDto);
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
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

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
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

  @GetMapping("/download-slip/{id}")
  public ResponseEntity<?> getRegistrationSlip(@PathVariable String id) {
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
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @GetMapping("/download-id-card/{id}")
  public ResponseEntity<?> getPatientIdCard(@PathVariable String id) {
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

  @GetMapping("/emergency-list")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<?> getAllEmergencyList() {
    try {
      return responseFactory.getResponse(patientRegInfoService.getAllEmergencyList());
    } catch (Exception ex) {
      log.error("Error in saving emergency registration {}", ex.getMessage());
      return responseFactory.errorResponse();
    }
  }

  @GetMapping("/emergency-by-id/{regId}")
  public ResponseEntity<?> findByEmergencyId(@PathVariable String regId) {
    try {
      return responseFactory.getResponse(patientRegInfoService.findByEmergencyId(regId));
    } catch (Exception e) {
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

  @GetMapping("/patientRelationTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getPatientRelationTypeEnumList() {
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

}
