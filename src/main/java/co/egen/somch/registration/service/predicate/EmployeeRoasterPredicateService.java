package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.QEmployeeRoaster;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class EmployeeRoasterPredicateService {

  private final static QEmployeeRoaster employeeRoaster = QEmployeeRoaster.employeeRoaster;

  public static Predicate employeeRoasterPredicateSearch(EmployeeRoasterSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    String searchTerm = searchDto.getSearchTerm();
    if (!StringUtils.isBlank(searchTerm)) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(employeeRoaster.shift.shortName.containsIgnoreCase(searchTerm));
      orBuilder.or(employeeRoaster.employee.fullName.containsIgnoreCase(searchTerm));
      orBuilder.or(employeeRoaster.department.name.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }

    if (!StringUtils.isBlank(searchDto.getId())) {
      builder.and(employeeRoaster.id.eq(searchDto.getId()));
    }

    if (!StringUtils.isBlank(searchDto.getDepartmentId())) {
      builder.and(employeeRoaster.departmentId.eq(searchDto.getDepartmentId()));
    }

    if (!StringUtils.isBlank(searchDto.getEmployeeId())) {
      builder.and(employeeRoaster.employeeId.eq(searchDto.getEmployeeId()));
    }

    if (!StringUtils.isBlank(searchDto.getShiftId())) {
      builder.and(employeeRoaster.shiftId.eq(searchDto.getShiftId()));
    }

    if (!StringUtils.isBlank(searchDto.getWorkingAreaId())) {
      builder.and(employeeRoaster.workingAreaId.eq(searchDto.getWorkingAreaId()));
    }

    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getToDate(), LocalTime.MAX);
      builder.and(employeeRoaster.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getEnabled())) {
      builder.and(employeeRoaster.enabled.eq(searchDto.getEnabled()));
    }
    return builder;
  }
}
