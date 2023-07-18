package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.DepartmentRoom;
import co.egen.somch.registration.entity.Room;

public class DepartmentRoomTransformService {

	public static DepartmentRoomDto mapDepartmentRoomDto(DepartmentRoom departmentRoom, DepartmentRoomDto departmentRoomDto){
		return departmentRoomDto
				.setId(departmentRoom.getId())
				//.setRoom(new RoomDto(departmentRoom.getRoom().getId()))
				.setRoomId(departmentRoom.getRoom().getId())
				//.setDepartment(new DepartmentDto(departmentRoom.getDepartment().getId()))
				.setDepartmentId(departmentRoom.getDepartment().getId());
	}
	
	public static DepartmentRoom mapDepartmentRoom(DepartmentRoom departmentRoom, DepartmentRoomDto departmentRoomDto){
		return departmentRoom
				.setId(departmentRoomDto.getId())
				.setRoom(new Room(departmentRoomDto.getRoomDto().getId()))
				.setRoomId(departmentRoomDto.getRoomDto().getId())
				.setDepartment(new Department(departmentRoomDto.getDepartmentDto().getId()))
				.setDepartmentId(departmentRoomDto.getDepartmentDto().getId());
	}
}
