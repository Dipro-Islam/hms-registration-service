package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.QEmployee;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.Objects;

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
    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumValue())) {
      builder.and(qEmployee.employeeTypeEnumValue.equalsIgnoreCase(searchDto.getEmployeeTypeEnumValue().toLowerCase()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeNcId())) {
      builder.and(qEmployee.employeeNcId.eq(searchDto.getEmployeeNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.or(qEmployee.fullName.containsIgnoreCase(searchDto.getName())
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

    builder.and(qEmployee.enabled.eq(true));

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
      orBuilder.or(qEmployee.fullName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.fatherName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.motherName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.employeeNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.contactNumber.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.emailOfficial.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.jobTitleName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.jobTypeName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.bloodGroup.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.religion.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.maritalStatus.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.employeeTypeEnumKey.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.employeeNcId.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }

    if ((!Objects.isNull(searchDto.getSystemAdminFlag())) && searchDto.getSystemAdminFlag().equals(true)) {
      builder.and(qEmployee.systemAdminFlag.eq(searchDto.getSystemAdminFlag()));
    }
    return builder;
  }

}
