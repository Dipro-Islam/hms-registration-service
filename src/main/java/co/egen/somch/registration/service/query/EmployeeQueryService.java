package co.egen.somch.registration.service.query;

import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.*;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

import static co.egen.somch.registration.service.predicate.BranchPredicateService.getBranchPredicate;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeQueryService {

  private final EntityManager entityManager;

  public Employee getEmployeeById(String id) {

    final QEmployee qEmployee = QEmployee.employee;
    final QEmployeeDepartment qEmployeeDepartment = QEmployeeDepartment.employeeDepartment;

    final JPAQuery<Employee> query = new JPAQuery<>(entityManager);
    return query.from(qEmployee)
        .leftJoin(qEmployee.employeeDepartmentList, qEmployeeDepartment).fetchJoin()
        .where(qEmployee.id.eq(id))
        .fetchFirst();
  }
}
