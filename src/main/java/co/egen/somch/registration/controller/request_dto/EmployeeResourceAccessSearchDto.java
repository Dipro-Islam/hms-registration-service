package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import lombok.Data;

import java.util.List;

@Data
public class EmployeeResourceAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	
	private String resourceId;
	
	private String resourceType;
	
	private String resourceWiseAccess;
	
	private Integer page;
	private Integer size = 10;
}
