package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.QEmployee;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;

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
      builder.and(qEmployee.fullName.containsIgnoreCase(searchDto.getName())
                     .and(qEmployee.firstName.containsIgnoreCase(searchDto.getName()))
                     .and(qEmployee.lastName.containsIgnoreCase(searchDto.getName()))
      );
    }
    if (!StringUtils.isEmpty(searchDto.getContactNumber())) {
      builder.and(qEmployee.contactNumber.eq(searchDto.getContactNumber()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getEmployeeNcIdList())) {
      builder.and(qEmployee.employeeNcId.in(searchDto.getEmployeeNcIdList()));
    }
    
    builder.and(qEmployee.enabled.eq(true));
    
    BooleanBuilder orBuilder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.and(qEmployee.fullName.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.contactNumber.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.email.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.jobTitleName.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.jobTypeName.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.bloodGroup.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.religion.containsIgnoreCase(searchTerm));
      orBuilder.and(qEmployee.maritalStatus.containsIgnoreCase(searchTerm));
    }
    return builder.and(orBuilder);
  }

}
