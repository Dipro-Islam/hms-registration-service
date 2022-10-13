package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeAccessDto;
import co.egen.somch.registration.entity.EmployeeAccess;


public class EmployeeAccessTransformService {

  public static EmployeeAccessDto mapEmployeeAccessDto(EmployeeAccess employeeAccess){
    return new EmployeeAccessDto()
      .setId(employeeAccess.getId())
      .setEmployeeId(employeeAccess.getEmployeeId())
      .setAccessEnumKey(employeeAccess.getAccessEnumKey())
      .setAccessEnumValue(employeeAccess.getAccessEnumValue());
  }

  public static EmployeeAccess mapEmployeeAccess(EmployeeAccessDto employeeResourceAccessDto){
    return new EmployeeAccess()
      .setId(employeeResourceAccessDto.getId())
      .setEmployeeId(employeeResourceAccessDto.getEmployeeId())
      .setAccessEnumKey(employeeResourceAccessDto.getAccessEnumKey())
      .setAccessEnumValue(employeeResourceAccessDto.getAccessEnumValue());
  }
}
