package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class RoomDto {
  private String id;
  private String name;
  private String description;
  private Integer capacity;
  private String size;

  private String floorId;
  private String floorName;
  private String buildingId;
  private String buildingName;

  public RoomDto(String id) {
    this.id = id;
  }
}
