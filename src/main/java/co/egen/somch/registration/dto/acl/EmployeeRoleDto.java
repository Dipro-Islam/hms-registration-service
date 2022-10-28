package co.egen.somch.registration.dto.acl;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class EmployeeRoleDto {

  private String id;

  private EmployeeDto employeeDto;

  private String employeeId;

  private RoleDto roleDto;

  private String roleId;

}
