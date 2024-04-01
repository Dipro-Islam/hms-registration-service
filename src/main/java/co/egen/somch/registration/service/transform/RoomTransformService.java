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
      .setRoomSize(room.getRoomSize())
      .setFloorId(room.getFloorId())
      .setFloorName(room.getFloorName())
      .setBuildingId(room.getBuildingId())
      .setBuildingName(room.getBuildingName())
      .setEnabled(room.getEnabled());
  }

  public static Room mapRoom(Room room, RoomDto roomDto) {
    return room
      .setId(roomDto.getId())
      .setName(roomDto.getName())
      .setDescription(roomDto.getDescription())
      .setCapacity(roomDto.getCapacity())
      .setRoomSize(roomDto.getRoomSize())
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
      .setRoomSize(room.getRoomSize())
      .setFloorId(room.getFloorId())
      .setFloorName(room.getFloorName())
      .setBuildingId(room.getBuildingId())
      .setBuildingName(room.getBuildingName());
  }

  public static Room mapRoomFromRoomWithDepartmentDto(Room room, RoomWithDepartmentDto roomWithDepartmentDto) {
    var rT = room.builder()
      .id(roomWithDepartmentDto.getId())
      .name(roomWithDepartmentDto.getName())
      .description(roomWithDepartmentDto.getDescription())
      .capacity(roomWithDepartmentDto.getCapacity())
      .roomSize(roomWithDepartmentDto.getRoomSize())
      .floorId(roomWithDepartmentDto.getFloorId())
      .floorName(roomWithDepartmentDto.getFloorName())
      .buildingId(roomWithDepartmentDto.getBuildingId())
      .buildingName(roomWithDepartmentDto.getBuildingName())
      .build()
      ;
    rT.setEnabled(roomWithDepartmentDto.getEnabled());
    return rT;
  }
}
