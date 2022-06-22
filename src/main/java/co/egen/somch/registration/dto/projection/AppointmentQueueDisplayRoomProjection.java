package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class AppointmentQueueDisplayRoomProjection {
  private String id;

  private String departmentId;
  private String departmentName;

  private String roomId;
  private String roomName;

  private String lookupDetailId;
  private String lookupDetailName;
  @Enumerated(EnumType.STRING)
  private LookupEnum lookupEnumKey;
  private String lookupEnumValue;

  @QueryProjection
  public AppointmentQueueDisplayRoomProjection(String id, String departmentId, String departmentName,
                                               String roomId, String roomName, String lookupDetailId, String lookupDetailName,
                                               LookupEnum lookupEnumKey, String lookupEnumValue) {
    this.id = id;
    this.departmentId = departmentId;
    this.departmentName = departmentName;
    this.roomId = roomId;
    this.roomName = roomName;
    this.lookupDetailId = lookupDetailId;
    this.lookupDetailName = lookupDetailName;
    this.lookupEnumKey = lookupEnumKey;
    this.lookupEnumValue = lookupEnumValue;
  }
}
