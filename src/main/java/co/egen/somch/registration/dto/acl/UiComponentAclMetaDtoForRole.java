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
public class UiComponentAclMetaDtoForRole {

  private String version;
  private List<String> uiComponentAclDtoIdList;

}
