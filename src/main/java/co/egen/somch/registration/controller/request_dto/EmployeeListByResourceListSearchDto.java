package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Setter
@Getter
public class EmployeeListByResourceListSearchDto {

  @Enumerated(EnumType.STRING)
  private ResourceEnum resourceEnumKey;
  private List<String> employeeIdList;
  private List<String> resourceIdList;
  @Enumerated(EnumType.STRING)
  private List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;
}
