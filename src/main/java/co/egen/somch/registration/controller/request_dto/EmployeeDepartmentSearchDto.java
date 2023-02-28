package co.egen.somch.registration.controller.request_dto;


import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeDepartmentSearchDto {

	private String employeeId;
	private String employeeName;

	private String departmentId;
	private String departmentName;



	private Integer page;
	private Integer size = 10;
}
