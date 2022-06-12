package co.egen.somch.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayRoomDto {
  private String id;
  private RoomDto roomDto;
  private String roomId;
  private DepartmentDto departmentDto;
  private String departmentId;
  private LookupDetailDto lookupDetail;
  private String lookupDetailId;

}
