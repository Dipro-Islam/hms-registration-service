package co.egen.somch.registration.service.query;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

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

}
