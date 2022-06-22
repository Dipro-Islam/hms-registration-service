package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeRoomDto;
import co.egen.somch.registration.entity.EmployeeRoom;

public class EmployeeRoomTransformService {

	public static EmployeeRoomDto mapEmployeeRoomDto(EmployeeRoom employeeRoom, EmployeeRoomDto employeeRoomDto){
		return employeeRoomDto
				.setId(employeeRoom.getId())
				.setRoomId(employeeRoom.getRoomId())
				.setEmployeeId(employeeRoom.getEmployeeId());
	}
	
	public static EmployeeRoom mapEmployeeRoom(EmployeeRoom employeeRoom, EmployeeRoomDto employeeRoomDto){
		return employeeRoom
				.setId(employeeRoomDto.getId())
				.setRoomId(employeeRoomDto.getRoomId())
				.setEmployeeId(employeeRoomDto.getEmployeeId());
	}
}
