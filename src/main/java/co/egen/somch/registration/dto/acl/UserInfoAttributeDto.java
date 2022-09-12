package co.egen.somch.registration.dto.acl;


import lombok.*;
import lombok.experimental.Accessors;

import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class UserInfoAttributeDto {

  private String keycloakUserId;
  private String emailAddress;
  private Set<String> departmentIdList;
  private Set<String> roomIdList;

}
