package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeBranchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeBranch;

public class EmployeeBranchTransformService {

  public static EmployeeBranchDto mapEmployeeBranchDto(EmployeeBranch employeeBranch, EmployeeBranchDto employeeBranchDto) {
    return employeeBranchDto
        .setId(employeeBranch.getId())
        .setBranchId(employeeBranch.getBranchId())
        .setEmployeeId(employeeBranch.getEmployeeId());
  }

  public static EmployeeBranch mapEmployeeBranch(EmployeeBranch employeeBranch, EmployeeBranchDto employeeBranchDto) {
    return employeeBranch
        .setBranch(new Branch(employeeBranchDto.getBranchId()))
        .setEmployee(new Employee(employeeBranchDto.getEmployeeId()));
  }
}
