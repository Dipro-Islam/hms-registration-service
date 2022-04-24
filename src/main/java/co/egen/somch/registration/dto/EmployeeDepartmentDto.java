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
//  @NotNull
  private EmployeeDto employee;
  private String employeePkId;
//  @NotNull
  private DepartmentDto department;
  private String departmentId;

}
