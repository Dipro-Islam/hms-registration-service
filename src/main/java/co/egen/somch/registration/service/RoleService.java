package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.Role;
import co.egen.somch.registration.entity.QRole;
import co.egen.somch.registration.repository.RoleRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.RolePredicateService;
import co.egen.somch.registration.service.transform.RoleTransformService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import javax.persistence.EntityManager;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleService {

  private final EntityManager entityManager;
  private final RoleRepository roleRepository;
  private final EntityValidationService entityValidationService;
  private final ModelMapper modelMapper2;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final ObjectMapper objectMapper;
  public RoleDto saveRole(RoleDto roleDto) {
    Role role = RoleTransformService.toRole(roleDto);
    Role savedRole = roleRepository.save(role);
    return RoleTransformService.toRoleDto(savedRole);
  }

  public RoleDto updateRole(String id, RoleDto roleDto) {
//    final QRole qRole = QRole.role;
//    final JPAQuery<Role> query = new JPAQuery<>(entityManager);
//    var role = query.from(qRole).where(qRole.id.eq(id)).fetchOne();
    Role role = RoleTransformService.toRole(roleDto);
    Role savedRole = roleRepository.save(role);
    return RoleTransformService.toRoleDto(savedRole);
  }

  public void disableRole(String id) {
    Optional<Role> roleOptional = roleRepository.findById(id);
    if (roleOptional.isEmpty()) {
      throw new NotFoundException(String.format("Role not found with id [%s]", id));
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

    List<RoleDto> roleDtoList = roleList.stream()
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

}
