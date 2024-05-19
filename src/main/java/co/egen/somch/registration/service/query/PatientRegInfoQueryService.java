package co.egen.somch.registration.service.query;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.PatientTypeWiseRegistrationCountDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientRegInfoQueryService {

  private final EntityManager entityManager;

  public List<PatientRegInfo> searchList(PatientRegistrationSearchDto searchDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    return new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto))
        .fetch();
  }

  public List<PatientRegInfo> getPatientRegInfoList(PatientRegistrationSearchDto searchDto) {
    Predicate predicate = PatientRegInfoPredicateService.printEmergencyRegisteredPatientList(searchDto);
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    return new JPAQuery<PatientRegInfo>(entityManager).from(qPatientRegInfo)
        .where(predicate)
        .fetch();
  }

  public Long getTotalPatientRegistrationCount(PatientRegistrationSearchDto searchDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    return new JPAQueryFactory(entityManager)
      .select(qPatientRegInfo.count())
      .from(qPatientRegInfo)
      .where(PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto))
      .fetchOne();
  }

  public List<PatientTypeWiseRegistrationCountDto> getDepartmentWiseTotalPrescription(PatientRegistrationSearchDto searchDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    return new JPAQueryFactory(entityManager)
      .select(qPatientRegInfo.patientTypeEnumKey, qPatientRegInfo.patientTypeEnumValue, qPatientRegInfo.patientTypeEnumKey.count())
      .from(qPatientRegInfo)
      .where(PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto))
      .groupBy(qPatientRegInfo.patientTypeEnumKey, qPatientRegInfo.patientTypeEnumValue)
      .fetch().stream()
      .map(itm-> PatientTypeWiseRegistrationCountDto.builder()
        .patientTypeEnumKey(itm.get(qPatientRegInfo.patientTypeEnumKey))
        .patientTypeEnumValue(itm.get(qPatientRegInfo.patientTypeEnumValue))
        .totalRegistrationCount(itm.get(qPatientRegInfo.patientTypeEnumKey.count()))
        .build()).collect(Collectors.toList());
  }


}
