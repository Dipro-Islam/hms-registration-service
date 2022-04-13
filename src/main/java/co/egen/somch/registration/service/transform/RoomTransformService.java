package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.Room;

public class RoomTransformService {

  public static RoomDto mapRoomDto(Room room, RoomDto roomDto) {
    return roomDto
      .setId(room.getId())
      .setName(room.getName())
      .setDescription(room.getDescription())
      .setCapacity(room.getCapacity())
      .setSize(room.getSize())
      .setFloorId(room.getFloorId())
      .setFloorName(room.getFloorName())
      .setBuildingId(room.getBuildingId())
      .setBuildingName(room.getBuildingName());
  }

  public static Room mapRoom(Room room, RoomDto roomDto) {
    return room
      .setId(roomDto.getId())
      .setName(roomDto.getName())
      .setDescription(roomDto.getDescription())
      .setCapacity(roomDto.getCapacity())
      .setSize(roomDto.getSize())
      .setFloorId(roomDto.getFloorId())
      .setFloorName(roomDto.getFloorName())
      .setBuildingId(roomDto.getBuildingId())
      .setBuildingName(roomDto.getBuildingName());
  }
}
