package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.Role;

import java.util.Objects;

public class RoleTransformService {

  public static RoleDto toRoleDto(Role role) {
    if(Objects.isNull(role)){ return null; }
    return RoleDto.builder()
      .id(role.getId())
      .name(role.getName())
      .showOnDD(role.getShowOnDD())
      .enabled(role.getEnabled())
      .uiComponentAclMetaDtoForRoleJson(role.getUiComponentAclMetaDtoForRoleJson())
      .build();
  }

  public static Role toRole(RoleDto roleDto) {
    if(Objects.isNull(roleDto)){ return null; }
    Role role = Role.builder()
      .id(roleDto.getId())
      .name(roleDto.getName())
      .uiComponentAclMetaDtoForRoleJson(roleDto.getUiComponentAclMetaDtoForRoleJson())
      .build();
    role.setEnabled(roleDto.getEnabled());
    role.setShowOnDD(roleDto.getShowOnDD());
    return role;
  }
}