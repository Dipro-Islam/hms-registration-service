package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.RoomDto;

import java.util.List;

public class RoomWithDepartmentDto extends RoomDto {

	private List<DepartmentDto> departmentList;
	
	public RoomWithDepartmentDto(List<DepartmentDto> departmentList) {
		super();
		this.departmentList = departmentList;
	}
	
}
