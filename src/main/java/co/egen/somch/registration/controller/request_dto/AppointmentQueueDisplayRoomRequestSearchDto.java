package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayRoomRequestSearchDto {
  
  @Enumerated(EnumType.STRING)
  private LookupEnum lookupEnumKey;
  
  private String lookupDetailId;
  
  private Integer serial;
}
