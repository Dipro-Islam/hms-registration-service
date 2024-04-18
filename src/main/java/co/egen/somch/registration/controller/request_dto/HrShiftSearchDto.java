package co.egen.somch.registration.controller.request_dto;


import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class HrShiftSearchDto extends SearchDto {
  private String searchTerm;
  private String id;
  private String name;
  private String shortName;
  private Boolean enabled;
}
