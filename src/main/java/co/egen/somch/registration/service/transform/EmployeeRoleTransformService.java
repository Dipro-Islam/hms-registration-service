package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.EmployeeRoleDto;
import co.egen.somch.registration.entity.EmployeeRole;

public class EmployeeRoleTransformService {

  public static EmployeeRoleDto toEmployeeRoleDto(EmployeeRole employeeRole) {
    return new EmployeeRoleDto()
      .setId(employeeRole.getId())
      .setEmployeeId(employeeRole.getEmployeeId())
      .setEmployeeDto(EmployeeTransformService.toEmployeeDto(employeeRole.getEmployee()) )
      .setRoleId(employeeRole.getRoleId())
      .setRoleDto(RoleTransformService.toRoleDto(employeeRole.getRole()))
      ;
  }

  public static EmployeeRole toEmployeeRole(EmployeeRoleDto employeeRoleDto) {
    return new EmployeeRole()
      .setId(employeeRoleDto.getId())
      .setEmployeeId(employeeRoleDto.getEmployeeId())
      .setEmployee(EmployeeTransformService.toEmployee(employeeRoleDto.getEmployeeDto()) )
      .setRoleId(employeeRoleDto.getRoleId())
      .setRole(RoleTransformService.toRole(employeeRoleDto.getRoleDto()))
      ;
  }
}