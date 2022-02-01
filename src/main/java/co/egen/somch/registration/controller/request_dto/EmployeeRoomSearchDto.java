package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

@Data
public class EmployeeRoomSearchDto {
	
	private String searchTerm;
	private Integer page;
	private Integer size = 10;
}
