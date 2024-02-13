package co.egen.somch.registration.controller.request_dto;


import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeDepartmentSearchDto {

	private String employeeId;
	private String employeeName;
	private EmployeeTypeEnum employeeTypeEnumKey;
	private String departmentId;
	private String departmentName;
	private List<String> employeeIdList;

	private Integer page;
	private Integer size = 10;
}
