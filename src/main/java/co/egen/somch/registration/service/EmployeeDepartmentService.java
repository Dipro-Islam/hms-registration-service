package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.transform.EmployeeDepartmentTransform;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeDepartmentService {

  private final EntityManager entityManager;
  private final EmployeeDepartmentRepository employeeDepartmentRepository;
  private final DepartmentRepository departmentRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  public EmployeeDepartmentDto save(EmployeeDepartmentDto employeeDepartmentDto) {
    return null;
  }

  public EmployeeDepartmentDto saveAll(Employee employee, List<String> departmentIdList) {

    List<Department> departmentList = departmentIdList.stream()
        .map(itm-> departmentRepository.findById(itm)
            .orElseThrow(()-> new UserInformException(String
                .format("Department not found with id [%s]", itm))))
        .collect(Collectors.toList());

    List<EmployeeDepartment> employeeDepartmentList = EmployeeDepartmentTransform
        .toEmployeeDepartmentList(employee, departmentList);

    employeeDepartmentRepository.saveAll(employeeDepartmentList);
    return null;
  }

  public Page<EmployeeDepartmentDto> search(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    return null;
  }

  public void delete(String employeeDepartmentId) {

  }
}