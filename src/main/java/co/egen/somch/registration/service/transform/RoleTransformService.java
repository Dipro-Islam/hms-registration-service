package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.Role;

import java.util.Objects;

public class RoleTransformService {

  public static RoleDto toRoleDto(Role role) {
    if(Objects.isNull(role)){ return null; }
    return new RoleDto()
      .setId(role.getId())
      .setName(role.getName())
      .setUiComponentAclMetaDtoForRoleJson(role.getUiComponentAclMetaDtoForRoleJson())
      ;
  }

  public static Role toRole(RoleDto roleDto) {
    if(Objects.isNull(roleDto)){ return null; }
    return new Role()
      .setId(roleDto.getId())
      .setName(roleDto.getName())
      .setUiComponentAclMetaDtoForRoleJson(roleDto.getUiComponentAclMetaDtoForRoleJson())
      ;
  }
}