package co.egen.somch.registration.service.validator;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.external_api.nid_verify.NidOrBrnInfoRequest;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientRegInfoValidatorService {

  private final EmployeeRepository employeeRepository;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public Boolean patientRegInfoValidationOnSaveByEmployee(PatientRegInfoDto patientRegInfoDto) {
    NidOrBrnInfoRequest nidOrBrnInfoRequest = new NidOrBrnInfoRequest();
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("nationalIdType")) {
      nidOrBrnInfoRequest.setType("nid");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      this.isNidOrBrnValidOnSave(nidOrBrnInfoRequest);
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("birthCertificateType")) {
      nidOrBrnInfoRequest.setType("brn");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber());
      this.isNidOrBrnValidOnSave(nidOrBrnInfoRequest);
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())) {
      throw new UserInformException("Name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())) {
      throw new UserInformException("Gender id or name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())) {
      throw new UserInformException("Phone number can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())) {
      throw new UserInformException("Date of birth can not be null");
    }
    return true;
  }

  public Boolean patientRegInfoValidationOnSaveByPatient(PatientRegInfoDto patientRegInfoDto) {
    NidOrBrnInfoRequest nidOrBrnInfoRequest = new NidOrBrnInfoRequest();
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("nationalIdType")) {
      nidOrBrnInfoRequest.setType("nid");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      this.isNidOrBrnValidOnSave(nidOrBrnInfoRequest);
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("birthCertificateType")) {
      nidOrBrnInfoRequest.setType("brn");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber());
      this.isNidOrBrnValidOnSave(nidOrBrnInfoRequest);
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())) {
      throw new UserInformException("Name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())) {
      throw new UserInformException("Gender id or name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())) {
      throw new UserInformException("Phone number can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())) {
      throw new UserInformException("Date of birth can not be null");
    }
    return true;
  }

  public Boolean patientRegInfoValidationOnUpdateByEmployee(PatientRegInfoDto patientRegInfoDto) {
    NidOrBrnInfoRequest nidOrBrnInfoRequest = new NidOrBrnInfoRequest();
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("nationalIdType")) {
      nidOrBrnInfoRequest.setType("nid");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      this.isNidOrBrnValidOnUpdate(nidOrBrnInfoRequest,patientRegInfoDto.getId());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("birthCertificateType")) {
      nidOrBrnInfoRequest.setType("brn");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber());
      this.isNidOrBrnValidOnUpdate(nidOrBrnInfoRequest,patientRegInfoDto.getId());
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())) {
      throw new UserInformException("Name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())) {
      throw new UserInformException("Gender id or name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())) {
      throw new UserInformException("Phone number can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())) {
      throw new UserInformException("Date of birth can not be null");
    }

    return true;
  }

  public Boolean patientRegInfoValidationOnUpdateByPatient(PatientRegInfoDto patientRegInfoDto) {

    NidOrBrnInfoRequest nidOrBrnInfoRequest = new NidOrBrnInfoRequest();
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("nationalIdType")) {
      nidOrBrnInfoRequest.setType("nid");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getNationalId());
      this.isNidOrBrnValidOnUpdate(nidOrBrnInfoRequest,patientRegInfoDto.getId());
    }
    if (Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType())
      && Objects.nonNull(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber())
      && patientRegInfoDto.getPatientRegInfoBasicDto().getGovtIdType().equals("birthCertificateType")) {
      nidOrBrnInfoRequest.setType("brn");
      nidOrBrnInfoRequest.setNidOrBrn(patientRegInfoDto.getPatientRegInfoBasicDto().getBirthCertificateNumber());
      this.isNidOrBrnValidOnUpdate(nidOrBrnInfoRequest,patientRegInfoDto.getId());
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())) {
      throw new UserInformException("Name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())) {
      throw new UserInformException("Gender id or name can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())) {
      throw new UserInformException("Phone number can not be null");
    }
    if (Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())) {
      throw new UserInformException("Date of birth can not be null");
    }
    return true;
  }

  @Transactional
  public Boolean isNidOrBrnValidOnSave(NidOrBrnInfoRequest nidOrBrnInfoRequest) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    if (nidOrBrnInfoRequest.getType().equals("nid")) {
      PatientRegInfo patientRegInfo1 = new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(qPatientRegInfo.nidVerified.eq(true)
          .and(qPatientRegInfo.nationalId.eq(nidOrBrnInfoRequest.getNidOrBrn()))
        ).fetchFirst();
      if (Objects.nonNull(patientRegInfo1)) {
        throw new UserInformException("This Nid is already used and verified");
      }
    } else if (nidOrBrnInfoRequest.getType().equals("brn")) {
      PatientRegInfo patientRegInfo2 = new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(qPatientRegInfo.brnVerified.eq(true)
          .and(qPatientRegInfo.birthCertificateNumber.eq(nidOrBrnInfoRequest.getNidOrBrn()))
        ).fetchFirst();
      if (Objects.nonNull(patientRegInfo2)) {
        throw new UserInformException("This Brn is already used and verified");
      }
    } else {
      throw new UserInformException("Unknown type");
    }
    return true;
  }


  @Transactional
  public Boolean isNidOrBrnValidOnUpdate(NidOrBrnInfoRequest nidOrBrnInfoRequest, String patientRegInfoId) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    if (nidOrBrnInfoRequest.getType().equals("nid")) {
      PatientRegInfo patientRegInfo1 = new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(qPatientRegInfo.nidVerified.eq(true)
          .and(qPatientRegInfo.nationalId.eq(nidOrBrnInfoRequest.getNidOrBrn()))
          .and(qPatientRegInfo.id.ne(patientRegInfoId))
        ).fetchFirst();
      if (Objects.nonNull(patientRegInfo1)) {
        throw new UserInformException("This Nid is already used and verified");
      }
    } else if (nidOrBrnInfoRequest.getType().equals("brn")) {
      PatientRegInfo patientRegInfo2 = new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(qPatientRegInfo.brnVerified.eq(true)
          .and(qPatientRegInfo.birthCertificateNumber.eq(nidOrBrnInfoRequest.getNidOrBrn()))
          .and(qPatientRegInfo.id.ne(patientRegInfoId))
        ).fetchFirst();
      if (Objects.nonNull(patientRegInfo2)) {
        throw new UserInformException("This Brn is already used and verified");
      }
    } else {
      throw new UserInformException("Unknown type");
    }
    return true;
  }
}
