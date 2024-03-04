package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.predicate.ApiInfoPredicateService;
import co.egen.somch.registration.service.predicate.EmployeeDepartmentPredicateService;
import co.egen.somch.registration.service.transform.ApiInfoTransformService;
import co.egen.somch.registration.service.transform.EmployeeDepartmentTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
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

  @org.springframework.transaction.annotation.Transactional
  public EmployeeDepartmentDto saveAll(Employee employee, List<String> departmentIdList) {
    List<Department> departmentList = departmentIdList.stream()
      .distinct()
      .map(itm -> departmentRepository.findById(itm)
        .orElseThrow(() -> new UserInformException(String
          .format("Department not found with id [%s]", itm))))
      .collect(Collectors.toList());

    List<EmployeeDepartment> employeeDepartmentList = EmployeeDepartmentTransform
      .toEmployeeDepartmentList(employee, departmentList);
    employeeDepartmentRepository.saveAll(employeeDepartmentList);
    return null;
  }

  public Page<EmployeeDepartmentDto> search(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    final QEmployee qEmployee = QEmployee.employee;
    final QDepartment qDepartment = QDepartment.department;
    final QEmployeeDepartment qEmployeeDepartment = QEmployeeDepartment.employeeDepartment;
    final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
    Predicate predicate = EmployeeDepartmentPredicateService.employeeWithDepartmentSearch(employeeDepartmentSearchDto);
    Pageable pageable = PageRequest.of(employeeDepartmentSearchDto.getPage(), employeeDepartmentSearchDto.getSize());
    var employeeDepartmentList = query.from(qEmployeeDepartment)
      .leftJoin(qEmployeeDepartment.employee, qEmployee).fetchJoin()
      .leftJoin(qEmployeeDepartment.department, qDepartment).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    if (!CollectionUtils.isEmpty(employeeDepartmentList)) {
      List<EmployeeDepartmentDto> employeeDepartmentDtoList = employeeDepartmentList.stream()
        .map(EmployeeDepartmentTransform::toEmployeeDepartmentDto)
        .collect(Collectors.toList());
      return new PageImpl<>(employeeDepartmentDtoList, pageable, query.fetchCount());
    }
    return null;
  }

  public void delete(String employeeDepartmentId) {

  }

}