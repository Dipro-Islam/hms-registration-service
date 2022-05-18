package co.egen.somch.registration.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class EmployeeDepartmentDto {

  private String id;
  private EmployeeDto employee;
  private String employeeId;
  private DepartmentDto department;
  private String departmentId;

}
