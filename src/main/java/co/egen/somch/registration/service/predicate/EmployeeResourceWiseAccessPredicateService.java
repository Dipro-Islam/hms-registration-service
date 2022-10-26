package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

public class EmployeeResourceWiseAccessPredicateService {

  private static final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;

  public static Predicate employeeResourceAccessSearch(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getEmployeeId())) {
      builder.or(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessSearchDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
      builder.or(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumKey())) {
      builder.or(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceEnumKey()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumValue())) {
      builder.or(qEmployeeResourceWiseAccess.resourceEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceEnumValue()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey())) {
      builder.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue())) {
      builder.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue()));
    }
    builder.and(qEmployeeResourceWiseAccess.enabled.eq(true));
    return builder;
  }

  public static Predicate resourceWiseAccessSearch(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceEnumKey()));
    }
    if (org.apache.commons.lang3.StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getSearchTerm())) {
      BooleanBuilder bb = new BooleanBuilder();
      bb.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue.containsIgnoreCase(employeeResourceWiseAccessSearchDto.getSearchTerm()));
      builder.and(bb);
    }
    if(CollectionUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()));
    }
    return builder;
  }

  public static Predicate searchDuplicate(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    BooleanBuilder bb = new BooleanBuilder();
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getId())) {
      bb.and(qEmployeeResourceWiseAccess.id.ne(employeeResourceWiseAccessDto.getId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceId())) {
      bb.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessDto.getResourceId()));
    }

    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceWiseAccessEnumKey())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessDto.getResourceWiseAccessEnumKey()));
    }

    return bb;

  }


}
