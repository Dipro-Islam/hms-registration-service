package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;

public class DepartmentTransformService {
	
	
	public static DepartmentDto getDepartmentDto(Department department){
		return new DepartmentDto()
			.setId(department.getId())
			.setDepartmentParentId(department.getDepartmentParentId())
			.setEnabled(department.getEnabled());
	}
	
	public static Department getDepartment(DepartmentDto departmentDto){
		return new Department()
			.setId(departmentDto.getId())
			.setDepartmentParentId(departmentDto.getDepartmentParentId());
	}
}
