package co.egen.somch.registration.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeRoleWithEmployeeAndRoleSearchDto;
import co.egen.somch.registration.dto.acl.EmployeeRoleDto;
import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRoleRepository;
import co.egen.somch.registration.repository.RoleRepository;
import co.egen.somch.registration.service.predicate.EmployeeRolePredicateService;
import co.egen.somch.registration.service.transform.EmployeeRoleTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoleService {

  private final EntityManager entityManager;
  private final EmployeeRoleRepository employeeRoleRepository;
  private final RoleRepository roleRepository;

  @org.springframework.transaction.annotation.Transactional
  public EmployeeRoleDto save(EmployeeRoleDto employeeRoleDto) {
    final QEmployeeRole qEmployeeRole = QEmployeeRole.employeeRole;
    final JPAQuery<EmployeeRole> query = new JPAQuery<>(entityManager);
    var employeeRoleT = query
      .from(qEmployeeRole)
      .where(qEmployeeRole.employeeId.eq(employeeRoleDto.getEmployeeDto().getId())
        .and(qEmployeeRole.roleId.eq(employeeRoleDto.getRoleDto().getId())))
      .fetchFirst();
    if (Objects.nonNull(employeeRoleT)) {
      throw new UserInformException("Employee already has this Role");
    }
    Optional<Role> roleOptional = this.roleRepository.findById(employeeRoleDto.getRoleDto().getId());
    if (roleOptional.isEmpty()) {
      throw new UserInformException("Role not found");
    }
    if (Objects.equals(roleOptional.get().getName(), "system-admin")) {
      throw new UserInformException("can not save user with role system admin");
    }
    var employeeRole = EmployeeRoleTransformService.toEmployeeRole(employeeRoleDto);
    var savedEmployeeRole = employeeRoleRepository.save(employeeRole);
    return EmployeeRoleTransformService.toEmployeeRoleDto(savedEmployeeRole);
  }

  @org.springframework.transaction.annotation.Transactional
  public EmployeeRoleDto saveEmployeeWithSystemAdminRole(EmployeeRoleDto employeeRoleDto) {
    OAuth2Authentication oAuth2Authentication = (OAuth2Authentication) SecurityContextHolder.getContext().getAuthentication();
    UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = (UsernamePasswordAuthenticationToken) oAuth2Authentication.getUserAuthentication();
    if (usernamePasswordAuthenticationToken.getAuthorities().parallelStream().noneMatch(e -> Objects.equals(e.getAuthority(), "super-admin"))) {
      throw new UserInformException("you are not super admin so can not save Employee With SystemAdmin Role");
    }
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
      .leftJoin(qEmployeeRole.employee, qEmployee).fetchJoin()
      .leftJoin(qEmployeeRole.role, qRole).fetchJoin()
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

  @org.springframework.transaction.annotation.Transactional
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