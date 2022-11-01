package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.EmployeeRoleWithEmployeeAndRoleSearchDto;
import co.egen.somch.registration.dto.acl.EmployeeRoleDto;
import co.egen.somch.registration.entity.EmployeeRole;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRole;
import co.egen.somch.registration.entity.QRole;
import co.egen.somch.registration.repository.EmployeeRoleRepository;
import co.egen.somch.registration.service.predicate.EmployeeRolePredicateService;
import co.egen.somch.registration.service.transform.EmployeeRoleTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoleService {

  private final EntityManager entityManager;
  private final EmployeeRoleRepository employeeRoleRepository;

  public EmployeeRoleDto save(EmployeeRoleDto employeeRoleDto) {
    var employeeRole = EmployeeRoleTransformService.toEmployeeRole(employeeRoleDto);
    var savedEmployeeRole = employeeRoleRepository.save(employeeRole);
    return EmployeeRoleTransformService.toEmployeeRoleDto(savedEmployeeRole);
  }

  public Page<EmployeeRoleDto> searchWithEmployeeAndRole(EmployeeRoleWithEmployeeAndRoleSearchDto employeeRoleWithEmployeeAndRoleSearchDto) {
    final QEmployeeRole qEmployeeRole = QEmployeeRole.employeeRole;
    final QEmployee qEmployee = QEmployee.employee;
    final QRole qRole = QRole.role;
    final JPAQuery<EmployeeRole> query = new JPAQuery<>(entityManager);

    Predicate predicate = EmployeeRolePredicateService.employeeRoleSearch(employeeRoleWithEmployeeAndRoleSearchDto);
    Pageable pageable = PageRequest.of(employeeRoleWithEmployeeAndRoleSearchDto.getPage(), employeeRoleWithEmployeeAndRoleSearchDto.getSize(),
      Sort.by("createdDate").descending());

    var employeeRoleList = query
      .from(qEmployeeRole)
      .leftJoin(qEmployeeRole.employee,qEmployee).fetchJoin()
      .leftJoin(qEmployeeRole.role,qRole).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qEmployeeRole.createdDate.desc())
      .fetch();

    List<EmployeeRoleDto> employeeRoleDtoList = employeeRoleList.parallelStream()
      .map(EmployeeRoleTransformService::toEmployeeRoleDto)
      .collect(Collectors.toList());

    return new PageImpl<>(employeeRoleDtoList, pageable, query.fetchCount());
  }


  public Boolean delete(String employeeRoleId) {
    final QEmployeeRole qEmployeeRole = QEmployeeRole.employeeRole;
    final JPAQuery<EmployeeRole> query = new JPAQuery<>(entityManager);

    var employeeRole = query.from(qEmployeeRole)
      .where(qEmployeeRole.id.eq(employeeRoleId))
      .fetchOne();

    employeeRoleRepository.delete(employeeRole);
    return true;
  }
}