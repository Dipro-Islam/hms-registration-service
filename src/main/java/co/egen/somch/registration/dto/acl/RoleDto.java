package co.egen.somch.registration.dto.acl;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RoleDto {

  private String id;
  private String name;
  private List<RoleApiInfoDto> roleApiInfoDtoList;
  private Boolean enabled;
  private Boolean showOnDD;
  private String uiComponentAclMetaDtoForRoleJson;  // { version: 'v1',uiComponentAclDtoIdList: ['1','4','4-1']}


}
