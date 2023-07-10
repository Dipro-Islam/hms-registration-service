package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.registration.controller.request_dto.EmployeeListByResourceListSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;
import java.util.stream.Collectors;

public class EmployeeResourceWiseAccessPredicateService {

  private static final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;

  public static Predicate employeeResourceAccessSearch(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getEmployeeId())) {
      builder.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessSearchDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
      builder.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceEnumKey()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumValue())) {
      builder.and(qEmployeeResourceWiseAccess.resourceEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceEnumValue()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue()));
    }
    builder.and(qEmployeeResourceWiseAccess.enabled.eq(true));
    return builder;
  }

  public static Predicate resourceWiseAccessSearch(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getEmployeeId())) {
      builder.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessSearchDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
      builder.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceNameIgnoreCase())) {
      builder.and(qEmployeeResourceWiseAccess.resourceName.containsIgnoreCase(
        employeeResourceWiseAccessSearchDto.getResourceNameIgnoreCase()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceEnumKey()));
    }
    if (CollectionUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()));
    }
    BooleanBuilder orBuilder = new BooleanBuilder();
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getSearchTerm())) {
      orBuilder.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue.containsIgnoreCase(employeeResourceWiseAccessSearchDto.getSearchTerm()));
    }
    return builder.and(orBuilder);
  }

  public static Predicate searchDuplicate(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    BooleanBuilder bb = new BooleanBuilder();
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getId())) {
      bb.and(qEmployeeResourceWiseAccess.id.ne(employeeResourceWiseAccessDto.getId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getEmployeeId())) {
      bb.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceId())) {
      bb.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessDto.getResourceId()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceWiseAccessEnumKey())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessDto.getResourceWiseAccessEnumKey()));
    }
    if (CollectionUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList()
        .stream().map(e -> e.getResourceWiseAccessEnumKey()).collect(Collectors.toList())));
    }

    return bb;

  }


  public static Predicate searchEmployeeList(EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    BooleanBuilder bb = new BooleanBuilder();

    if (ObjectUtils.isNotEmpty(employeeListByResourceListSearchDto.getResourceEnumKey())) {
      bb.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeListByResourceListSearchDto.getResourceEnumKey()));
    }

    if (ObjectUtils.isNotEmpty(employeeListByResourceListSearchDto.getEmployeeIdList())) {
      bb.and(qEmployeeResourceWiseAccess.employeeId.in(employeeListByResourceListSearchDto.getEmployeeIdList()));
    }

    if (ObjectUtils.isNotEmpty(employeeListByResourceListSearchDto.getResourceIdList())) {
      bb.and(qEmployeeResourceWiseAccess.resourceId.in(employeeListByResourceListSearchDto.getResourceIdList()));
    }

    if (ObjectUtils.isNotEmpty(employeeListByResourceListSearchDto.getResourceWiseAccessEnumList())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeListByResourceListSearchDto.getResourceWiseAccessEnumList()));
    }

    bb.and(qEmployeeResourceWiseAccess.enabled.eq(true));

    return bb;

  }


  public static Predicate duplicateAuthorityTransfer(EmployeeResourceWiseAccessDto accessDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (StringUtils.isNotEmpty(accessDto.getEmployeeId())) {
      builder.and(qEmployeeResourceWiseAccess.employeeId.eq(accessDto.getEmployeeId()));
    }
    if (Objects.nonNull(accessDto.getResourceEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(accessDto.getResourceEnumKey()));
    }
    if (StringUtils.isNotEmpty(accessDto.getResourceId())) {
      builder.and(qEmployeeResourceWiseAccess.resourceId.eq(accessDto.getResourceId()));
    }
    if (Objects.nonNull(accessDto.getResourceWiseAccessEnumKey())) {
      builder.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(accessDto.getResourceWiseAccessEnumKey()));
    }
    return builder;
  }


}
