package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.enums.file_service.FileCategoryEnum;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.FileUploadDownloadService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(path = "/file-upload-download")
@Slf4j
@AllArgsConstructor
public class FileUploadDownloadController extends BadRequestHandler {

  private final FileUploadDownloadService fileUploadDownloadService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping("/prescription-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> prescriptionFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.PatientPrescriptionRelatedFile.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @PostMapping("/employee-signature-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> employeeSignatureUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.EmployeeSignature.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @PostMapping("/invoice-refund-document-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> invoiceRefundDocumentUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.BILLING_CANCEL_REFUND_ITEM_FILE.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @PostMapping("/patient-police-case-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> patientPoliceCaseFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.PatientPoliceCaseFile.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @PostMapping("/patient-icu-consent-file")
  public ResponseEntity<ApiResponse<FileInfoDto>> patientIcuConsentFile(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.PatientIcuConsentFile.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @PostMapping("/opd-bill-collection-file")
  public ResponseEntity<ApiResponse<FileInfoDto>> opdBillCollectionFile(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.OpdBillCollectionFile.toString());
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
  }

  @GetMapping(value = "/download", produces = "application/octet-stream")
  public ResponseEntity<?> download(@RequestParam("fileId") String fileId) {
    try {
      final HttpHeaders headers = new HttpHeaders();
      headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
      headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
      byte[] file = this.fileUploadDownloadService.download(fileId);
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


  @PostMapping("/employee-profile-image-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> employeeProfileImageUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
    ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.EmployeeProfilePicture.toString());
    t.getBody().getData().setFileRootPath(null);
    t.getBody().getData().setFileRelativePath(null);
    return t;
  }

  @PostMapping("/patient-death-registration-nid-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> patientDeathRegistrationNidFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
    ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.PatientDeathRegistrationNidFile.toString());
    t.getBody().getData().setFileRootPath(null);
    t.getBody().getData().setFileRelativePath(null);
    return t;
  }

  @PostMapping("/out-sample-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> outSampleFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
    ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.PatientDeathRegistrationNidFile.toString());
    t.getBody().getData().setFileRootPath(null);
    t.getBody().getData().setFileRelativePath(null);
    return t;
  }

  @PostMapping("/death-declaration-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> deathDeclarationFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
    ResponseEntity<ApiResponse<FileInfoDto>> t = fileUploadDownloadService.upload(file, FileCategoryEnum.DeathDeclarationFile.toString());
    t.getBody().getData().setFileRootPath(null);
    t.getBody().getData().setFileRelativePath(null);
    return t;
  }
  

  @PostMapping("/document-record-file-upload")
  public ResponseEntity<ApiResponse<FileInfoDto>> documentRecordFileUpload(
    @RequestPart(value = "file") MultipartFile file
  ) {
      ResponseEntity<ApiResponse<FileInfoDto>> uploadedFile = fileUploadDownloadService.upload(file,
              FileCategoryEnum.DocumentRecordFile.toString());
      
      uploadedFile.getBody().getData().setFileRootPath(null);
      uploadedFile.getBody().getData().setFileRelativePath(null);
    return uploadedFile;
  }

  @GetMapping(value = "/employee-profile-image-download", produces = "application/octet-stream")
  public ResponseEntity<?> employeeProfileImageDownload(@RequestParam("fileId") String fileId) {
    final HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
    headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
    byte[] file = this.fileUploadDownloadService.download(fileId);
    return ResponseEntity.ok()
      .headers(headers)
      .contentLength(file.length)
      .contentType(MediaType.APPLICATION_OCTET_STREAM)
      .body(file);
  }

}
