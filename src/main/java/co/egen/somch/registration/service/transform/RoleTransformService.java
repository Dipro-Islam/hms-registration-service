package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.Role;

public class RoleTransformService {

  public static RoleDto toRoleDto(Role role) {
    return new RoleDto()
      .setId(role.getId())
      .setName(role.getName())
      .setUiComponentAclMetaDtoForRoleJson(role.getUiComponentAclMetaDtoForRoleJson())
      ;
  }

  public static Role toRole(RoleDto roleDto) {
    return new Role()
      .setId(roleDto.getId())
      .setName(roleDto.getName())
      .setUiComponentAclMetaDtoForRoleJson(roleDto.getUiComponentAclMetaDtoForRoleJson())
      ;
  }
}