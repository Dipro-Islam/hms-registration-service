package co.egen.somch.registration.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayRoomRequestDto {
  private List<String> roomIdList;
  private String lookupDetailId;
}
