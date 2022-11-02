package co.egen.somch.registration.proxy.pharmacy_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StoreDto {

  private String id;

  private String storeName;

  private String shortName;

  @JsonProperty("isCentral")
  private boolean isCentral;
}