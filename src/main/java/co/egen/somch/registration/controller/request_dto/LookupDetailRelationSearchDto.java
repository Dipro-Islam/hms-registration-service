package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LookupDetailRelationSearchDto extends SearchDto {

  private List<String> idList;

  private String searchTerm;

}
