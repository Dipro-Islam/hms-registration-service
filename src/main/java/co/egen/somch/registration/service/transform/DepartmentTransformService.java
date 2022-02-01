package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;

public class DepartmentTransformService {
	
	
	public static DepartmentDto mapDepartmentDto(Department department,DepartmentDto departmentDto){
		return departmentDto
			.setId(department.getId())
			.setName(department.getName())
			.setDepartmentParentId(department.getDepartmentParentId())
			.setEnabled(department.getEnabled());
	}
	
	public static Department mapDepartment(Department department,DepartmentDto departmentDto){
		return department
			.setId(departmentDto.getId())
			.setName(departmentDto.getName())
			.setDepartmentParentId(departmentDto.getDepartmentParentId());
	}
}
