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
public class RoleSearchDto {

  private List<String> idList;
  private List<String> nameList;

  private Boolean enabled;

  private Integer page;
  private Integer size = 10;
}
