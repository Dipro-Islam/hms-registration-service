package co.egen.somch.registration.controller.response_dto;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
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
