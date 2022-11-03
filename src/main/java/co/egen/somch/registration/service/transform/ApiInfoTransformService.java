package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.entity.ApiInfo;

public class ApiInfoTransformService {

  public static ApiInfoDto toApiInfoDto(ApiInfo apiInfo) {
    return new ApiInfoDto()
      .setId(apiInfo.getId())
      .setMethod(apiInfo.getMethod())
      .setUri(apiInfo.getUri())
      .setModuleEnumKey(apiInfo.getModuleEnumKey())
      ;
  }

  public static ApiInfo toApiInfo(ApiInfoDto apiInfoDto) {
    return new ApiInfo()
      .setId(apiInfoDto.getId())
      .setMethod(apiInfoDto.getMethod())
      .setUri(apiInfoDto.getUri())
      .setModuleEnumKey(apiInfoDto.getModuleEnumKey())
      ;
  }
}