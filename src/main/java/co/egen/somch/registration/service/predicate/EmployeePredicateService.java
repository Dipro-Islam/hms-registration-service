package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.QEmployee;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.Optional;

public class EmployeePredicateService {

  private static final QEmployee qEmployee = QEmployee.employee;
  
  public static Predicate getEmployeeSearchPredicate(EmployeeSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

//    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumKey())) {
//      boolean isValue = Arrays.stream(EmployeeTypeEnum.values())
//        .anyMatch(t -> t.name().equals(searchDto.getEmployeeTypeEnumKey().trim()));
//      if (isValue) {
//        builder.and(qEmployee.employeeTypeEnumKey.eq(
//          EmployeeTypeEnum.valueOf(searchDto.getEmployeeTypeEnumKey().trim())
//          )
//        );
//      }
//    }
//    if (!StringUtils.isEmpty(searchDto.getEmployeeId())) {
//      builder.and(qEmployee.employeeId.containsIgnoreCase(searchDto.getEmployeeId()));
//    }
//    Optional.ofNullable(searchDto.getEmployeeIdList()).ifPresent(itm-> builder.and(qEmployee.id.in(itm)));
//
//    if (!StringUtils.isEmpty(searchDto.getName())) {
//      builder.and(
//        qEmployee.fullName.containsIgnoreCase(searchDto.getName())
//          .or(qEmployee.firstName.containsIgnoreCase(searchDto.getName()))
//          .or(qEmployee.lastName.containsIgnoreCase(searchDto.getName()))
//      );
//    }
//    if (!StringUtils.isEmpty(searchDto.getContactNumber())) {
//      builder.and(qEmployee.contactNumber.containsIgnoreCase(searchDto.getContactNumber()));
//    }
//    if (!CollectionUtils.isEmpty(searchDto.getEmployeeIdList())) {
//      builder.and(qEmployee.employeeId.in(searchDto.getEmployeeIdList()));
//    }
    
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.or(qEmployee.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumKey())) {
      boolean isValue = Arrays.stream(EmployeeTypeEnum.values())
        .anyMatch(t -> t.name().equals(searchDto.getEmployeeTypeEnumKey().trim()));
      if (isValue) {
        builder.or(qEmployee.employeeTypeEnumKey.eq(
          EmployeeTypeEnum.valueOf(searchDto.getEmployeeTypeEnumKey().trim())
          )
        );
      }
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeTypeEnumValue())) {
      builder.or(qEmployee.employeeTypeEnumValue.equalsIgnoreCase(searchDto.getEmployeeTypeEnumValue().toLowerCase()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmployeeId())) {
      builder.or(qEmployee.employeeId.eq(searchDto.getEmployeeId()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.or(qEmployee.fullName.containsIgnoreCase(searchDto.getName())
                     .or(qEmployee.firstName.containsIgnoreCase(searchDto.getName()))
                     .or(qEmployee.lastName.containsIgnoreCase(searchDto.getName()))
      );
    }
    if (!StringUtils.isEmpty(searchDto.getContactNumber())) {
      builder.or(qEmployee.contactNumber.eq(searchDto.getContactNumber()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getEmployeeIdList())) {
      builder.or(qEmployee.employeeId.in(searchDto.getEmployeeIdList()));
    }
    
    builder.and(qEmployee.enabled.eq(true));
    
    BooleanBuilder orBuilder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(qEmployee.fullName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.contactNumber.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.email.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.jobTitleName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.jobTypeName.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.bloodGroup.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.religion.containsIgnoreCase(searchTerm));
      orBuilder.or(qEmployee.maritalStatus.containsIgnoreCase(searchTerm));
    }
    return builder.and(orBuilder);
  }

}
