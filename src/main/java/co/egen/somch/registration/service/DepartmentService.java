package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.DepartmentSearchDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Optional;

import static co.egen.somch.registration.service.predicate.DepartmentPredicateService.departmentSearch;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentService {

  private final EntityManager entityManager;
  private final DepartmentRepository departmentRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);
    var departmentList = query.from(qDepartment)
      .where(qDepartment.name.equalsIgnoreCase(departmentDto.getName()))
      .fetch();
    if (departmentList.size() > 0) {
      throw new UserInformException("Department name already exist");
    }
    Department department = DepartmentTransformService.toDepartment(departmentDto);
    Department savedDepartment = departmentRepository.save(department);
    return DepartmentTransformService.toDepartmentDto(savedDepartment);
  }

  @org.springframework.transaction.annotation.Transactional
  public DepartmentDto updateDepartment(String id, DepartmentDto departmentDto) {
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);
    var departmentList = query.from(qDepartment)
      .where(qDepartment.name.equalsIgnoreCase(departmentDto.getName())
        .and(qDepartment.id.ne(departmentDto.getId())))
      .fetch();
    if (departmentList.size() > 0) {
      throw new UserInformException("Department name already exist");
    }
    Department department = entityValidationService.validateDepartment(id);
    var d = DepartmentTransformService.toDepartment(departmentDto);
    var d2 = departmentRepository.save(d);
    return DepartmentTransformService.toDepartmentDto(d2);
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableDepartment(String id) {
    Optional<Department> departmentOptional = departmentRepository.findById(id);
    if (departmentOptional.isEmpty()) {
      throw new UserInformException(String.format("Department not found with id [%s]", id));
    }
    departmentOptional.ifPresent(department -> {
      department.setEnabled(false);
      departmentRepository.save(department);
    });
  }

  public DepartmentDto getDepartmentById(String id) {
    Optional<Department> departmentOptional = departmentRepository.findById(id);
    if (departmentOptional.isEmpty()) {
      throw new UserInformException(String.format("Department not found with id [%s]", id));
    }
    return departmentOptional.map(d -> DepartmentTransformService.toDepartmentDto(d))
      .orElse(new DepartmentDto());
  }

  public Page<DepartmentDto> searchDepartment(DepartmentSearchDto departmentSearchDto) {
    final QDepartment dept = QDepartment.department;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);
    Predicate predicate = departmentSearch(departmentSearchDto);
    Pageable pageable = PageRequest.of(departmentSearchDto.getPage(), departmentSearchDto.getSize(),
      Sort.by("createdDate").descending());
    var departmentList = query.from(dept)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(dept.createdDate.desc())
      .fetch();
    return new PageImpl<>(DepartmentTransformService.toDepartmentDtoList(departmentList),
      pageable, query.fetchCount());
  }

  public Page<DepartmentDto> getAllDepartmentPage(DepartmentSearchDto departmentSearchDto) {
    Predicate predicate = departmentSearch(departmentSearchDto);
    final QDepartment dept = QDepartment.department;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);
    var departmentList = query.from(dept)
      .where(predicate)
      .orderBy(dept.createdDate.desc())
      .fetch();
    return new PageImpl<>(DepartmentTransformService.toDepartmentDtoList(departmentList));
  }

}
