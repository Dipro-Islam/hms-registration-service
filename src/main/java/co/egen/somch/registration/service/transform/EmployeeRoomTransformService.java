package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.entity.Room;

public class EmployeeRoomTransformService {

	public static EmployeeRoomDto mapEmployeeRoomDto(EmployeeRoom employeeRoom, EmployeeRoomDto employeeRoomDto){
		return employeeRoomDto
				.setId(employeeRoom.getId())
				//.setRoom(new RoomDto(employeeRoom.getRoom().getId()))
				.setRoomId(employeeRoom.getRoom().getId())
				//.setEmployee(new EmployeeDto(employeeRoom.getEmployee().getId()))
				.setEmployeeId(employeeRoom.getEmployee().getId());
	}
	
	public static EmployeeRoom mapEmployeeRoom(EmployeeRoom employeeRoom, EmployeeRoomDto employeeRoomDto){
		return employeeRoom
				.setId(employeeRoomDto.getId())
				.setRoom(new Room(employeeRoomDto.getRoom().getId()))
				.setRoomId(employeeRoomDto.getRoom().getId())
				.setEmployee(new Employee(employeeRoomDto.getEmployee().getId()))
				.setEmployeeId(employeeRoomDto.getEmployee().getId());
	}
}
