package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.Data;

@Data
public class BranchSearchDto extends SearchDto {
  private String id;
  private String name;
}
