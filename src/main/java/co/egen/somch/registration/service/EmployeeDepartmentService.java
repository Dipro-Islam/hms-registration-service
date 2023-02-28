package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeDepartmentService {

  private final EntityManager entityManager;
  private final EmployeeDepartmentRepository employeeDepartmentRepository;
  private final DepartmentRepository roleRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  public EmployeeDepartmentDto save(EmployeeDepartmentDto employeeDepartmentDto) {
    return null;
  }

  public Page<EmployeeDepartmentDto> search(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    return null;
  }

  public void delete(String employeeDepartmentId) {

  }
}