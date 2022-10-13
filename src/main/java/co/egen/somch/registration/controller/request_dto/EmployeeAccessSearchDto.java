package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.AccessEnum;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeAccessSearchDto {

  private String searchTerm;

  private List<String> employeeIdList;

//  @Enumerated(EnumType.STRING)
//  private AccessEnum accessEnumKey;
  private List<AccessEnum> accessEnumKeyList;

  private Boolean isDefault;

  private Integer page;
  private Integer size = 10;
}
