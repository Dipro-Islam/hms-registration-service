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
public class PatientRegInfoForFileController {
  
  private final PatientRegInfoService patientRegInfoService;
  private final ApiResponseEntityFactory responseFactory;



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



}
