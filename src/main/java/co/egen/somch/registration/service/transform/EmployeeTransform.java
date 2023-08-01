package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.registration.entity.Employee;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeTransform {

  public static Employee toEmployee(EmployeeWithPasswordDto employeeWithPasswordDto) {
    var employee = new Employee();
    BeanUtils.copyProperties(employeeWithPasswordDto, employee);
    return employee;
  }

  public static EmployeeDto toEmployeeDto(Employee employee) {
    var dto = new EmployeeDto();
    BeanUtils.copyProperties(employee, dto);
    return dto;
  }

  public static List<EmployeeDto> toEmployeeDtoList(List<Employee> list) {

    return list.parallelStream()
        .map(EmployeeTransform::toEmployeeDto)
        .collect(Collectors.toList());
  }
}
