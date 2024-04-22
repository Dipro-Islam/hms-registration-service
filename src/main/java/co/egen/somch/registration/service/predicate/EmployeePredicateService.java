package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.QEmployee;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class EmployeePredicateService {

  private static final QEmployee qEmployee = QEmployee.employee;

  public static Predicate getEmployeeSearchPredicate(EmployeeSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(qEmployee.id.eq(searchDto.getId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getIdList())) {
      builder.and(qEmployee.id.in(searchDto.getIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumKey())) {
      boolean isValue = Arrays.stream(EmployeeTypeEnum.values())
        .anyMatch(t -> t.name().equals(searchDto.getEmployeeTypeEnumKey().trim()));
      if (isValue) {
        builder.and(qEmployee.employeeTypeEnumKey.eq(
            EmployeeTypeEnum.valueOf(searchDto.getEmployeeTypeEnumKey().trim())
          )
        );
      }
    }
    if (!CollectionUtils.isEmpty(searchDto.getEmployeeTypeEnumKeyList())) {
      List<EmployeeTypeEnum> t = searchDto.getEmployeeTypeEnumKeyList().stream().map(EmployeeTypeEnum::valueOf).collect(Collectors.toList());
      builder.and(qEmployee.employeeTypeEnumKey.in(t));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumValue())) {
      builder.and(qEmployee.employeeTypeEnumValue.equalsIgnoreCase(searchDto.getEmployeeTypeEnumValue().toLowerCase()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeNcId())) {
      builder.and(qEmployee.employeeNcId.eq(searchDto.getEmployeeNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getUsername())) {
      builder.and(qEmployee.username.eq(searchDto.getUsername()));
    }
    if (!StringUtils.isEmpty(searchDto.getUsernameCic())) {
      builder.and(qEmployee.username.containsIgnoreCase(searchDto.getUsernameCic()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(qEmployee.fullName.containsIgnoreCase(searchDto.getName())
        .or(qEmployee.firstName.containsIgnoreCase(searchDto.getName()))
        .or(qEmployee.lastName.containsIgnoreCase(searchDto.getName()))
      );
    }
    if (!StringUtils.isEmpty(searchDto.getContactNumber())) {
      builder.and(qEmployee.contactNumber.eq(searchDto.getContactNumber()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getEmployeeNcIdList())) {
      builder.and(qEmployee.employeeNcId.in(searchDto.getEmployeeNcIdList()));
    }
    if(ObjectUtils.isNotEmpty(searchDto.getEnabled())) {
      builder.and(qEmployee.enabled.eq(searchDto.getEnabled()));
    }

    if (StringUtils.isNotEmpty(searchDto.getUsernameFullNameEmployeeNcIdAutoSearch())) {
      BooleanBuilder orBuilder2 = new BooleanBuilder();
      orBuilder2.or(qEmployee.username.containsIgnoreCase(searchDto.getUsernameFullNameEmployeeNcIdAutoSearch()));
      orBuilder2.or(qEmployee.fullName.containsIgnoreCase(searchDto.getUsernameFullNameEmployeeNcIdAutoSearch()));
      orBuilder2.or(qEmployee.employeeNcId.containsIgnoreCase(searchDto.getUsernameFullNameEmployeeNcIdAutoSearch()));
      builder.and(orBuilder2);
    }

    if (StringUtils.isNotEmpty(searchDto.getSearchTerm())) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(qEmployee.employeeNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.username.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.fullName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.firstName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.lastName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.contactNumber.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.employeeTypeEnumValue.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }

    if (!Objects.isNull(searchDto.getSystemAdminFlag())) {
      builder.and(qEmployee.systemAdminFlag.eq(searchDto.getSystemAdminFlag()));
    }
    return builder;
  }

}
