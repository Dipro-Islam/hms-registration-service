package co.egen.somch.registration.proxy.pharmacy_service.dto;

import co.egen.somch.common.dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StoreSearchDto extends SearchDto {

  private String id;
  private List<String> idList;
  private String name;
  private String shortName;
  @JsonProperty("isCentral")
  private Boolean isCentral;
  private String searchTerm;
}
