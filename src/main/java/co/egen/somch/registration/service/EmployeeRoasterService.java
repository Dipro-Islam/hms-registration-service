package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeRoasterDto;
import co.egen.somch.common.dto.registration_service.ShiftDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRoasterRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeeRoasterPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

import static co.egen.somch.common.utill.TransformUtil.copyList;
import static co.egen.somch.common.utill.TransformUtil.copyProp;

@Service
@RequiredArgsConstructor
public class EmployeeRoasterService {
  private final EntityManager entityManager;
  private final EmployeeRoasterRepository employeeRoasterRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public Boolean save(List<EmployeeRoasterDto> employeeRoasterDtoList) {
    if (CollectionUtils.isEmpty(employeeRoasterDtoList)) {
      throw new UserInformException("employee roaster info cannot be null");
    }
    employeeRoasterDtoList.stream().forEach(employeeRoasterDto -> {
      if (Objects.isNull(employeeRoasterDto.getEmployeeId())) {
        throw new UserInformException("employee info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getDepartmentId())) {
        throw new UserInformException("department info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getShiftId())) {
        throw new UserInformException("shift info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getFromDate())) {
        throw new UserInformException("from date cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getToDate())) {
        throw new UserInformException("to date cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getEnabled())) {
        throw new UserInformException("enable employee roaster info");
      }
    });

    List<EmployeeRoaster> employeeRoasterList = copyList(employeeRoasterDtoList, EmployeeRoaster.class);
    employeeRoasterList.stream().forEach(employeeRoaster -> {
      employeeRoaster.setDepartment(Department.builder().id(employeeRoaster.getDepartmentId()).build());
      employeeRoaster.setEmployee(Employee.builder().id(employeeRoaster.getEmployeeId()).build());
      employeeRoaster.setShift(Shift.builder().id(employeeRoaster.getShiftId()).build());
      employeeRoaster.setEnabled(true);
    });
    employeeRoasterRepository.saveAll(employeeRoasterList);
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<EmployeeRoasterDto> search(EmployeeRoasterSearchDto searchDto) {
    Predicate predicate = EmployeeRoasterPredicateService.employeeRoasterPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QDepartment qDepartment = QDepartment.department;
    final QEmployee qEmployee = QEmployee.employee;
    final QShift qShift = QShift.shift;
    final QEmployeeRoaster qEmployeeRoaster = QEmployeeRoaster.employeeRoaster;
    final JPAQuery<EmployeeRoaster> query = new JPAQuery<>(entityManager);
    List<EmployeeRoaster> employeeRoasterList = query.from(qEmployeeRoaster)
            .innerJoin(qEmployeeRoaster.department, qDepartment).fetchJoin()
            .innerJoin(qEmployeeRoaster.employee, qEmployee).fetchJoin()
            .innerJoin(qEmployeeRoaster.shift, qShift).fetchJoin()
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();

    List<EmployeeRoasterDto> employeeRoasterDtoList = copyList(employeeRoasterList, EmployeeRoasterDto.class);
    employeeRoasterDtoList.stream().forEach(employeeRoasterDto -> {
      EmployeeRoaster roaster = employeeRoasterList.stream()
              .filter(employeeRoaster -> employeeRoaster.getEmployeeId().equals(employeeRoasterDto.getEmployeeId()))
              .findFirst().orElseThrow(()-> new UserInformException("Invalid data"));
      employeeRoasterDto.setDepartment(copyProp(roaster.getDepartment(), DepartmentDto.class));
      employeeRoasterDto.setEmployee(copyProp(roaster.getEmployee(), EmployeeDto.class));
      employeeRoasterDto.setShift(copyProp(roaster.getShift(), ShiftDto.class));
    });
    return new PageImpl<>(employeeRoasterDtoList, pageable, query.fetchCount());
  }
}
