package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.registration.entity.EmployeeResourceWiseAccess;

import java.util.Objects;

public class EmployeeResourceWiseAccessTransformService {

  public static EmployeeResourceWiseAccessDto mapEmployeeResourceWiseAccessDto(EmployeeResourceWiseAccess employeeResourceWiseAccess) {
    return new EmployeeResourceWiseAccessDto()
      .setId(employeeResourceWiseAccess.getId())
      .setEmployeeId(employeeResourceWiseAccess.getEmployeeId())
      .setResourceId(employeeResourceWiseAccess.getResourceId())
      .setResourceName(employeeResourceWiseAccess.getResourceName())
      .setResourceEnumKey(employeeResourceWiseAccess.getResourceEnumKey())
      .setResourceEnumValue(employeeResourceWiseAccess.getResourceEnumValue())
      .setResourceWiseAccessEnumKey(employeeResourceWiseAccess.getResourceWiseAccessEnumKey())
      .setResourceWiseAccessEnumValue(employeeResourceWiseAccess.getResourceWiseAccessEnumValue());
  }

  public static EmployeeResourceWiseAccess mapEmployeeResourceWiseAccess(EmployeeResourceWiseAccessDto employeeResourceAccessDto) {
    return new EmployeeResourceWiseAccess()
      .setId(employeeResourceAccessDto.getId())
      .setEmployeeId(employeeResourceAccessDto.getEmployeeId())
      .setResourceId(employeeResourceAccessDto.getResourceId())
      .setResourceName(employeeResourceAccessDto.getResourceName())
      .setResourceEnumKey(employeeResourceAccessDto.getResourceEnumKey())
      .setResourceEnumValue(employeeResourceAccessDto.getResourceEnumKey().getValue())
      .setResourceWiseAccessEnumKey(Objects.nonNull(employeeResourceAccessDto.getResourceWiseAccessEnumKey()) ?
        employeeResourceAccessDto.getResourceWiseAccessEnumKey() : null)
      .setResourceWiseAccessEnumValue(Objects.nonNull(employeeResourceAccessDto.getResourceWiseAccessEnumKey()) ?
        employeeResourceAccessDto.getResourceWiseAccessEnumKey().getValue() : null)
      .setIsDefault(employeeResourceAccessDto.getIsDefault());
  }
}
