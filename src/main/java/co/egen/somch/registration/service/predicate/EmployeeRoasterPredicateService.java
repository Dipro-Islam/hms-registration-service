package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.QEmployeeRoaster;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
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
      orBuilder.or(employeeRoaster.hrShift.shortName.containsIgnoreCase(searchTerm));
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
      builder.and(employeeRoaster.hrShiftId.eq(searchDto.getShiftId()));
    }

    if (!StringUtils.isBlank(searchDto.getWardId())) {
      builder.and(employeeRoaster.wardId.eq(searchDto.getWardId()));
    }

    if (!StringUtils.isBlank(searchDto.getWorkingAreaId())) {
      builder.and(employeeRoaster.workingAreaId.eq(searchDto.getWorkingAreaId()));
    }

    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(employeeRoaster.roasterDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }

    if (Objects.nonNull(searchDto.getEnabled())) {
      builder.and(employeeRoaster.enabled.eq(searchDto.getEnabled()));
    }
    return builder;
  }
}
