package co.egen.somch.registration.service.query;

import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.EmployeeRoaster;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRoaster;
import co.egen.somch.registration.entity.QHrShift;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

import static co.egen.somch.registration.service.predicate.EmployeeRoasterPredicateService.employeeRoasterPredicateSearch;

@Service
@RequiredArgsConstructor
public class EmployeeRoasterQueryService {

  private final EntityManager entityManager;

  public List<EmployeeRoaster> searchList(EmployeeRoasterSearchDto searchDto) {
    final QEmployeeRoaster qEmployeeRoaster = QEmployeeRoaster.employeeRoaster;
    final QEmployee qEmployee = QEmployee.employee;
    final QHrShift qHrShift = QHrShift.hrShift;

    return new JPAQuery<EmployeeRoaster>(entityManager).from(qEmployeeRoaster)
      .innerJoin(qEmployeeRoaster.employee, qEmployee).fetchJoin()
      .innerJoin(qEmployeeRoaster.hrShift, qHrShift).fetchJoin()
      .where(employeeRoasterPredicateSearch(searchDto))
      .orderBy(qEmployeeRoaster.roasterDate.asc())
      .fetch();
  }

}
