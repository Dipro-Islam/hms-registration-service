package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
//TODO need to move/call this to/from common
public class RoomAccessSearchDto {

  private List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;
  private List<String> departmentIdList;
}
