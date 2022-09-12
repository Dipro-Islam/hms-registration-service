package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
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
public class AppointmentQueueDisplayRoomRequestSearchDto {
  
  @Enumerated(EnumType.STRING)
  private LookupEnum lookupEnumKey;
  
  private String lookupDetailId;
  
  private Integer serial;
}
