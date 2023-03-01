package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeDepartment;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeDepartmentTransform {

  public static EmployeeDepartment toEmployeeDepartment(Employee employee, Department department) {
    var entity = new EmployeeDepartment();
    entity.setEmployee(employee);
    entity.setDepartment(department);
    return entity;
  }

  public static List<EmployeeDepartment> toEmployeeDepartmentList(Employee employee, List<Department> list) {
    return list.stream()
        .map(itm-> EmployeeDepartmentTransform.toEmployeeDepartment(employee, itm))
        .collect(Collectors.toList());
  }


  public static EmployeeDepartmentDto toEmployeeDepartmentDto(EmployeeDepartment employeeDepartment) {
    var employeeDepartmentDto = new EmployeeDepartmentDto();
    BeanUtils.copyProperties(employeeDepartment, employeeDepartmentDto);
    employeeDepartmentDto.setEmployeeDto(EmployeeTransformService.toEmployeeDto(employeeDepartment.getEmployee()));
    employeeDepartmentDto.setDepartmentDto(DepartmentTransformService.toDepartmentDto(employeeDepartment.getDepartment()));
    return employeeDepartmentDto;
  }


}
