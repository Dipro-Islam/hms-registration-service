package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeBranchSearchDto;
import co.egen.somch.registration.entity.QEmployeeBranch;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class EmployeeBranchPredicateService {

  private final static QEmployeeBranch qEmployeeBranch = QEmployeeBranch.employeeBranch;

  public static Predicate getEmployeeBranchPredicate(EmployeeBranchSearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getBranchId())) {
      builder.and(qEmployeeBranch.branchId.eq(searchDto.getBranchId()));
    }
    if (Objects.nonNull(searchDto.getEmployeeId())) {
      builder.and(qEmployeeBranch.employeeId.eq(searchDto.getEmployeeId()));
    }

    builder.and(qEmployeeBranch.enabled.eq(true));
    return builder;
  }
}
