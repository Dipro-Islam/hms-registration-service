package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

import java.util.List;

@Data
public class DepartmentSearchDto {
	
	private String searchTerm;
	private Integer page;
	private Integer size = 10;
	private List<String> departmentIdList;
}
