package co.egen.somch.registration.dto.acl;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RoleApiInfoDto {

  private String id;
  private RoleDto roleDto;
  private String roleDtoId;
  private ApiInfoDto apiInfoDto;
  private String apiInfoDtoId;

}
