package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

@Data
public class EmployeeSearchDto {
  private String employeeTypeEnumKey;
  private String employeeId;
  private String name;
  private String contactNumber;

	private String searchTerm;
	private Integer page;
	private Integer size = 10;
}
