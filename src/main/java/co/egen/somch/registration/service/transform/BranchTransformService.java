package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.Room;

public class BranchTransformService {

  public static BranchDto mapBranchDto(Branch branch, BranchDto branchDto) {
    return branchDto
        .setId(branch.getId())
        .setName(branch.getName());
  }

  public static Branch mapBranch(Branch branch, BranchDto branchDto) {
    return branch
        .setName(branchDto.getName());
  }

//  public static RoomDto mapRoomDtoFromRoomWithDepartmentDto(Room room, RoomDto roomDto) {
//    return roomDto
//        .setId(room.getId())
//        .setName(room.getName())
//        .setDescription(room.getDescription())
//        .setCapacity(room.getCapacity())
//        .setSize(room.getSize())
//        .setFloorId(room.getFloorId())
//        .setFloorName(room.getFloorName())
//        .setBuildingId(room.getBuildingId())
//        .setBuildingName(room.getBuildingName());
//  }
//
//  public static Room mapRoomFromRoomWithDepartmentDto(Room room, RoomWithDepartmentDto roomWithDepartmentDto) {
//    return room
//        .setId(roomWithDepartmentDto.getId())
//        .setName(roomWithDepartmentDto.getName())
//        .setDescription(roomWithDepartmentDto.getDescription())
//        .setCapacity(roomWithDepartmentDto.getCapacity())
//        .setSize(roomWithDepartmentDto.getSize())
//        .setFloorId(roomWithDepartmentDto.getFloorId())
//        .setFloorName(roomWithDepartmentDto.getFloorName())
//        .setBuildingId(roomWithDepartmentDto.getBuildingId())
//        .setBuildingName(roomWithDepartmentDto.getBuildingName());
//  }
}
