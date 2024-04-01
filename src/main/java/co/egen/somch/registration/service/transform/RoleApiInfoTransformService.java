package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.entity.ApiInfo;
import co.egen.somch.registration.entity.Role;
import co.egen.somch.registration.entity.RoleApiInfo;

import java.util.List;
import java.util.stream.Collectors;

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
      .setRole( new Role(roleApiInfoDto.getRoleDto().getId()))
      .setRoleId(roleApiInfoDto.getRoleDto().getId())
      .setApiInfo(new ApiInfo(roleApiInfoDto.getApiInfoDto().getId()))
      .setApiInfoId(roleApiInfoDto.getApiInfoDto().getId())
      ;
  }

  public static List<String> toRoleApiInfoIdDtoList(List<RoleApiInfo> roleApiInfoList) {
    return roleApiInfoList.parallelStream().map(RoleApiInfo::getId).collect(Collectors.toList());
  }

  public static List<String> toRoleApiInfoDtoIdList(List<RoleApiInfoDto> roleApiInfoList) {
    return roleApiInfoList.parallelStream().map(RoleApiInfoDto::getId).collect(Collectors.toList());
  }

  public static List<RoleApiInfoDto> toRoleApiInfoDtoList(List<RoleApiInfo> roleApiInfoList) {
    return roleApiInfoList.parallelStream().map(RoleApiInfoTransformService::toRoleApiInfoDto).collect(Collectors.toList());
  }

  public static List<RoleApiInfo> toRoleApiInfoList(List<RoleApiInfoDto> roleApiInfoDtoList) {
    return roleApiInfoDtoList.parallelStream().map(RoleApiInfoTransformService::toRoleApiInfo).collect(Collectors.toList());
  }
}