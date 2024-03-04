package co.egen.somch.registration.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.EmployeeRole;
import co.egen.somch.registration.entity.QEmployeeRole;
import co.egen.somch.registration.entity.QRole;
import co.egen.somch.registration.entity.Role;
import co.egen.somch.registration.repository.RoleRepository;
import co.egen.somch.registration.service.predicate.RolePredicateService;
import co.egen.somch.registration.service.transform.RoleTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleService {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;
  private final RoleRepository roleRepository;

  @org.springframework.transaction.annotation.Transactional
  public RoleDto saveRole(RoleDto roleDto) {
    Role role = RoleTransformService.toRole(roleDto);
    Role savedRole = roleRepository.save(role);
    return RoleTransformService.toRoleDto(savedRole);
  }

  @org.springframework.transaction.annotation.Transactional
  public RoleDto updateRole(String id, RoleDto roleDto) {
//    final QRole qRole = QRole.role;
//    final JPAQuery<Role> query = new JPAQuery<>(entityManager);
//    var role = query.from(qRole).where(qRole.id.eq(id)).fetchOne();
    Role role = RoleTransformService.toRole(roleDto);
    Role savedRole = roleRepository.save(role);
    return RoleTransformService.toRoleDto(savedRole);
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableRole(String id) {
    Optional<Role> roleOptional = roleRepository.findById(id);
    if (roleOptional.isEmpty()) {
      throw new UserInformException(String.format("Role not found with id [%s]", id));
    }
    roleOptional.ifPresent(role -> {
      role.setEnabled(false);
      roleRepository.save(role);
    });
  }

  public Page<RoleDto> searchRole(RoleSearchDto roleSearchDto) {
    final QRole qRole = QRole.role;
    final JPAQuery<Role> query = new JPAQuery<>(entityManager);
    Predicate predicate = RolePredicateService.roleSearch(roleSearchDto);
    Pageable pageable = PageRequest.of(roleSearchDto.getPage(), roleSearchDto.getSize(),
      Sort.by("createdDate").descending());
    var roleList = query.from(qRole)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qRole.createdDate.desc())
      .fetch();
    List<RoleDto> roleDtoList = roleList.parallelStream()
      .map(RoleTransformService::toRoleDto)
      .collect(Collectors.toList());
   /* List<String> s = null;
    try {
      s = objectMapper.readValue(roleDtoList.get(0).getUiComponentAclMetaDtoForRoleJson(), new TypeReference<List<String>>(){});
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }
    s.forEach(System.out::println);
    System.out.println(roleDtoList.get(0).getUiComponentAclMetaDtoForRoleJson());*/
    return new PageImpl<>(roleDtoList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public List<RoleDto> currentEmployeeRole(RoleSearchDto roleSearchDto) {
    final QRole qRole = QRole.role;
    final QEmployeeRole qEmployeeRole = QEmployeeRole.employeeRole;
    final JPAQuery<EmployeeRole> query = new JPAQuery<>(entityManager);
    List<EmployeeRole> employeeRoleList = query.from(qEmployeeRole)
      .leftJoin(qEmployeeRole.role, qRole).fetchJoin()
      .where(qEmployeeRole.employeeId.eq(currentEmployeeProvider.getCurrentEmployee().getId()))
      .fetch();
    var roleList = employeeRoleList.parallelStream().map(e -> e.getRole()).collect(Collectors.toList());
    List<RoleDto> roleDtoList = roleList.parallelStream()
      .map(RoleTransformService::toRoleDto)
      .collect(Collectors.toList());
    return roleDtoList;
  }
}
