package co.egen.somch.registration.service;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.dto.registration_service.PatientRegDocDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.file_service.FileCategoryEnum;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.registration.controller.request_dto.*;
import co.egen.somch.registration.dto.report.EmergencyPatientRegInfoReportDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.ReportResourceEnum;
import co.egen.somch.registration.proxy.file_service.FileService;
import co.egen.somch.registration.repository.PatientRegDocRepository;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.common.ReportResourceService;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import co.egen.somch.registration.service.query.PatientRegInfoQueryService;
import co.egen.somch.registration.service.transform.PatientRegDocTransformService;
import co.egen.somch.registration.service.transform.PatientRegInfoTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.registration.service.transform.PatientRegInfoTransformService.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileUploadDownloadService {

  private final EntityManager entityManager;
  private final PatientRegInfoRepository patientRegInfoRepository;
  private final FileService fileService;


  public ResponseEntity<ApiResponse<FileInfoDto>> upload(MultipartFile file,String fileCategory) {
    if(Objects.equals(fileCategory,FileCategoryEnum.PatientPrescriptionRelatedFile.toString())){
      return fileService.fileUpload(file, FileCategoryEnum.PatientPrescriptionRelatedFile.toString());
    }
    else if(Objects.equals(fileCategory,FileCategoryEnum.BILLING_CANCEL_REFUND_ITEM_FILE.toString())){
      return fileService.fileUpload(file, FileCategoryEnum.BILLING_CANCEL_REFUND_ITEM_FILE.toString());
    }
    throw new UserInformException("file category is unknown");

  }

  public byte[] download(String fileId) {

    return fileService.getFile(fileId);
  }


}
