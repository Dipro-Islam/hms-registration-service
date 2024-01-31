package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.external_api.dghs_employee.DghsEmployee;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.transform.EmployeeTransform;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DghsEmployeeService {

  private final DghsEmployeeApiService dghsEmployeeApiService;
  private final EmployeeRepository employeeRepository;

  public EmployeeDto getDghsEmployeeById(String id) {

    DghsEmployee dghsEmployee = dghsEmployeeApiService.getDghsEmployeeById(id);
    Employee employee = EmployeeTransform.toEmployee(dghsEmployee);
//    employeeRepository.save(employee);
    return EmployeeTransform.toEmployeeDto(employee);
  }

  public List<EmployeeDto> getDghsEmployeeList(Map<String,String> allParams) {

    List<DghsEmployee> dghsEmployeeList = dghsEmployeeApiService.getDghsEmployeeList(allParams);
    List<Employee> employeeList = dghsEmployeeList.stream()
        .map(EmployeeTransform::toEmployee)
        .collect(Collectors.toList());
    return EmployeeTransform.toEmployeeDtoList(employeeList);
  }
}
