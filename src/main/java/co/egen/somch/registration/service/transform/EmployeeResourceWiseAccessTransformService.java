package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.registration.entity.EmployeeResourceWiseAccess;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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


  public static List<EmployeeResourceWiseAccess> toEmployeeResourceWiseAccessList(EmployeeResourceWiseAccessDto accessDto,
                                                                                  List<ResourceWiseAccessEnum> newAcessEnumList) {
    return newAcessEnumList.parallelStream()
        .map(itm-> {
          var access = new EmployeeResourceWiseAccess();
          access.setEmployeeId(accessDto.getEmployeeId());
          access.setResourceId(accessDto.getResourceId());
          access.setResourceName(accessDto.getResourceName());
          access.setResourceEnumKey(ResourceEnum.STORE);
          access.setResourceEnumValue(ResourceEnum.STORE.getValue());
          access.setResourceWiseAccessEnumKey(itm);
          access.setResourceWiseAccessEnumValue(itm.getValue());
          return access;
        }).collect(Collectors.toList());
  }
}
