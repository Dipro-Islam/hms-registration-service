package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.LookupEnum;
import co.egen.somch.registration.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class LookupDetailDto {

  private String id;

  @NotEmpty
  private String name;
  private String description;

  private LookupDetailDto parentLookupDetail;
  private String parentId;

  private Integer serialNo;

  @NotEmpty
  @Enumerated(EnumType.STRING)
  private LookupEnum lookupEnumKey;

  private String lookupEnumValue;

  @Enumerated(EnumType.STRING)
  private StatusEnum statusEnumKey;

  private String statusEnumValue;

  private Boolean enabled;

  public LookupDetailDto(String id) {
    this.id = id;
  }
}
