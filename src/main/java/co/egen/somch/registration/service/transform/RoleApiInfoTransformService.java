package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.entity.RoleApiInfo;

public class RoleApiInfoTransformService {

  public static RoleApiInfoDto toRoleApiInfoDto(RoleApiInfo role) {
    return new RoleApiInfoDto()
      .setId(role.getId())

      ;
  }

  public static RoleApiInfo toRoleApiInfo(RoleApiInfoDto roleDto) {
    return new RoleApiInfo()
      .setId(roleDto.getId())
      ;
  }
}