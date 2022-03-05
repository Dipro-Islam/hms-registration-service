package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

@Data
public class DepartmentEmployeeRoomSearchDto {
	
	private String departmentId;
	private String employeeId;
  private String employeeType;
  private String roomId;
	private Integer page;
	private Integer size = 10;
}
