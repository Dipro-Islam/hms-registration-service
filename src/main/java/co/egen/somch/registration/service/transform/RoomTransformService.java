package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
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

  public static RoomDto mapRoomDtoFromRoomWithDepartmentDto(Room room, RoomDto roomDto) {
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

  public static Room mapRoomFromRoomWithDepartmentDto(Room room, RoomWithDepartmentDto roomWithDepartmentDto) {
    return room
      .setId(roomWithDepartmentDto.getId())
      .setName(roomWithDepartmentDto.getName())
      .setDescription(roomWithDepartmentDto.getDescription())
      .setCapacity(roomWithDepartmentDto.getCapacity())
      .setSize(roomWithDepartmentDto.getSize())
      .setFloorId(roomWithDepartmentDto.getFloorId())
      .setFloorName(roomWithDepartmentDto.getFloorName())
      .setBuildingId(roomWithDepartmentDto.getBuildingId())
      .setBuildingName(roomWithDepartmentDto.getBuildingName());
  }
}
