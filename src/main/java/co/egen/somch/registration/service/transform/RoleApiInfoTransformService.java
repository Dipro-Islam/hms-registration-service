package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.entity.RoleApiInfo;

public class RoleApiInfoTransformService {

  public static RoleApiInfoDto toRoleApiInfoDto(RoleApiInfo roleApiInfo) {
    return new RoleApiInfoDto()
      .setId(roleApiInfo.getId())
      .setRoleDtoId(roleApiInfo.getRoleId())
      .setApiInfoDtoId(roleApiInfo.getApiInfoId())
      ;
  }

  public static RoleApiInfo toRoleApiInfo(RoleApiInfoDto roleApiInfoDto) {
    return new RoleApiInfo()
      .setId(roleApiInfoDto.getId())
      .setRoleId(roleApiInfoDto.getRoleDtoId())
      .setApiInfoId(roleApiInfoDto.getRoleDtoId())
      ;
  }
}