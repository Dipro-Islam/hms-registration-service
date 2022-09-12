package co.egen.somch.registration.controller.response_dto;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class QueueDisplayRoomDepartmentResponse {
  private String id;
  private RoomDto roomDto;
  private String roomId;
  private DepartmentDto departmentDto;
  private String departmentId;
  private LookupDetailDto lookupDetail;
  private String lookupDetailId;
}
