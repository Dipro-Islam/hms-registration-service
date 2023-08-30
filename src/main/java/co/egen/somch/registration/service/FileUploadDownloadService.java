package co.egen.somch.registration.service;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.enums.file_service.FileCategoryEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.file_service.FileService;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileUploadDownloadService {

  private final EntityManager entityManager;
  private final PatientRegInfoRepository patientRegInfoRepository;
  private final FileService fileService;

  public ResponseEntity<ApiResponse<FileInfoDto>> upload(MultipartFile file, String fileCategory) {
    if (Objects.equals(fileCategory, FileCategoryEnum.PatientPrescriptionRelatedFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.PatientPrescriptionRelatedFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.BILLING_CANCEL_REFUND_ITEM_FILE.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.BILLING_CANCEL_REFUND_ITEM_FILE.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.EmployeeProfilePicture.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.EmployeeProfilePicture.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.PatientPoliceCaseFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.PatientPoliceCaseFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.PatientDeathRegistrationNidFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.PatientDeathRegistrationNidFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.PatientIcuConsentFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.PatientIcuConsentFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.OpdBillCollectionFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.OpdBillCollectionFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.DeathDeclarationFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.DeathDeclarationFile.toString());
    }
    else if (Objects.equals(fileCategory, FileCategoryEnum.DocumentRecordFile.toString())) {
      return fileService.fileUpload(file, FileCategoryEnum.DocumentRecordFile.toString());
    }
    throw new UserInformException("File category is unknown");
  }

  public byte[] download(String fileId) {
    return fileService.getFile(fileId);
  }

}
