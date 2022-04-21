package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QEmployeeDepartment;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.DepartmentPredicateService;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentService {

  private final EntityManager entityManager;
  private final DepartmentRepository departmentRepository;
  private final EntityValidationService entityValidationService;

  public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
    Department department = DepartmentTransformService.mapDepartment(new Department(), departmentDto);
    Department savedDepartment = departmentRepository.save(department);
    return DepartmentTransformService.mapDepartmentDto(savedDepartment, new DepartmentDto());
  }

  public DepartmentDto updateDepartment(String id, DepartmentDto departmentDto) {
    Optional<Department> departmentOptional = departmentRepository.findById(id);
    if (departmentOptional.isEmpty()) {
      throw new NotFoundException(String.format("Department not found with id [%s]", id));
    }
    var ref = new Object() {
      Department updatedDepartment;
    };
    departmentOptional.ifPresent(department -> {
      department.setDepartmentParentId(Optional.ofNullable(departmentDto.getDepartmentParentId()).orElse(null));
      department.setName(departmentDto.getName());
      department.setReportHeader(departmentDto.getReportHeader());
      department.setDepartmentHead(departmentDto.getDepartmentHead());
      department.setClinical(departmentDto.getClinical() == null ? false : true);
      department .setDental(departmentDto.getDental() == null ? false : true);
      department.setMedical(departmentDto.getMedical() == null ? false : true);
      department .setIpd(departmentDto.getIpd() == null ? false : true);
      department .setPathology(departmentDto.getPathology() == null ? false : true);
      department .setRadiology(departmentDto.getRadiology() == null ? false : true);
      department.setDefaultInd(departmentDto.getDefaultInd() == null ? false : true);
      department.setCashPoint(departmentDto.getCashPoint() == null ? false : true);
      department.setEye(departmentDto.getEye() == null ? false : true);
      department.setDispensary(departmentDto.getDispensary() == null ? false : true);
      department.setCentralStore(departmentDto.getCentralStore() == null ? false : true);
      department.setPrescriptionStore(departmentDto.getPrescriptionStore() == null ? false : true);
      department.setRequisitionTo(departmentDto.getRequisitionTo() == null ? false : true);
      department.setEnabled(true);
      ref.updatedDepartment = departmentRepository.save(department);
    });
    return DepartmentTransformService.mapDepartmentDto(ref.updatedDepartment, new DepartmentDto());
  }

  public void disableDepartment(String id) {
    Optional<Department> departmentOptional = departmentRepository.findById(id);
    if (departmentOptional.isEmpty()) {
      throw new NotFoundException(String.format("Department not found with id [%s]", id));
    }
    departmentOptional.ifPresent(department -> {
      department.setEnabled(false);
      departmentRepository.save(department);
    });
  }

  public DepartmentDto getDepartmentById(String id) {
    Optional<Department> departmentOptional = departmentRepository.findById(id);
    if (departmentOptional.isEmpty()) {
      throw new NotFoundException(String.format("Department not found with id [%s]", id));
    }
    return departmentOptional.map(d -> DepartmentTransformService.mapDepartmentDto(d, new DepartmentDto()))
      .orElse(new DepartmentDto());
  }

  public Page<DepartmentDto> searchDepartment(DepartmentSearchDto departmentSearchDto) {
    Predicate predicate = DepartmentPredicateService.departmentSearch(departmentSearchDto);
    Pageable pageable = PageRequest.of(departmentSearchDto.getPage(), departmentSearchDto.getSize(),
      Sort.by("createdBy").descending());
    var resultPageList = departmentRepository.findAll(predicate, pageable);
    var resultList = resultPageList.getContent().stream()
      .map(d -> DepartmentTransformService.mapDepartmentDto(d, new DepartmentDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
  }

  public Page<DepartmentDto> getAllDepartmentPage(DepartmentSearchDto departmentSearchDto) {
    Predicate predicate = DepartmentPredicateService.departmentSearch(departmentSearchDto);

    var resultList = StreamSupport.stream(
        departmentRepository.findAll(predicate).spliterator(), false
      )
      .map(dept -> DepartmentTransformService.mapDepartmentDto(dept, new DepartmentDto()))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public List<DepartmentDto> getDepartmentListByEmployeeIdAndType(String employeeId, String employeeType) {
    entityValidationService.validateEmployeeByIdAndType(employeeId, employeeType);
    final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
    final QDepartment d = QDepartment.department;
    final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);

    return query.from(ed)
      .leftJoin(ed.department, d)
      .where(
        ed.enabled.eq(true)
          .and(ed.employeeId.eq(employeeId))
          .and(ed.employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)))
      )
      .fetch()
      .stream()
      .map(edp -> {
        var departmentDto = new DepartmentDto();
        BeanUtils.copyProperties(edp.getDepartment(), departmentDto);
        return departmentDto;
      }).collect(Collectors.toList());
  }
}
