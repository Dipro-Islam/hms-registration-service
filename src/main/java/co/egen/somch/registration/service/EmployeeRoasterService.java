package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeRoasterDto;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRoasterRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeeRoasterPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

import static co.egen.somch.common.utill.TransformUtil.copyList;

@Service
@RequiredArgsConstructor
public class EmployeeRoasterService {
  private final EntityManager entityManager;
  private final EmployeeRoasterRepository employeeRoasterRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public Boolean save(List<EmployeeRoasterDto> employeeRoasterDtoList) {
    List<EmployeeRoaster> employeeRoasterList = copyList(employeeRoasterDtoList, EmployeeRoaster.class);
    employeeRoasterList.stream().forEach(employeeRoaster -> {
      employeeRoaster.setDepartment(Department.builder().id(employeeRoaster.getDepartmentId()).build());
      employeeRoaster.setEmployee(Employee.builder().id(employeeRoaster.getEmployeeId()).build());
      employeeRoaster.setShift(Shift.builder().id(employeeRoaster.getShiftId()).build());
    });
    employeeRoasterRepository.saveAll(employeeRoasterList);
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<EmployeeRoasterDto> search(EmployeeRoasterSearchDto searchDto) {
    Predicate predicate = EmployeeRoasterPredicateService.employeeRoasterPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QEmployeeRoaster qEmployeeRoaster = QEmployeeRoaster.employeeRoaster;
    final JPAQuery<EmployeeRoaster> query = new JPAQuery<>(entityManager);
    List<EmployeeRoaster> employeeRoasterList = query.from(qEmployeeRoaster)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();

    List<EmployeeRoasterDto> employeeRoasterDtoList = copyList(employeeRoasterList, EmployeeRoasterDto.class);
    return new PageImpl<>(employeeRoasterDtoList, pageable, query.fetchCount());
  }
}
