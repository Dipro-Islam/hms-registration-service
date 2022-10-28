package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class ApiInfoSearchByRoleApiInfoDto {

  private List<String> roleApiInfoDtoIdList;
  private List<String> roleIdList;

  private Integer page;
  private Integer size = 10;
  
}
