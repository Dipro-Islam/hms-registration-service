package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeResourceAccessDto;
import co.egen.somch.registration.entity.EmployeeResourceAccess;

public class EmployeeResourceAccessTransformService {
	
	public static EmployeeResourceAccessDto mapEmployeeResourceAccessDto(EmployeeResourceAccess employeeResourceAccess){
		
		return new EmployeeResourceAccessDto()
			.setId(employeeResourceAccess.getId())
			.setEmployeeId(employeeResourceAccess.getEmployeeId())
			.setResourceId(employeeResourceAccess.getResourceId())
			.setResourceEnum(employeeResourceAccess.getResourceEnum())
			.setResourceWiseAccessEnum(employeeResourceAccess.getResourceWiseAccessEnum());
	}
	
	public static EmployeeResourceAccess mapEmployeeResourceAccess(EmployeeResourceAccessDto employeeResourceAccessDto){
		return new EmployeeResourceAccess()
			.setId(employeeResourceAccessDto.getId())
			.setEmployeeId(employeeResourceAccessDto.getEmployeeId())
			.setResourceId(employeeResourceAccessDto.getResourceId())
			.setResourceEnum(employeeResourceAccessDto.getResourceEnum())
			.setResourceWiseAccessEnum(employeeResourceAccessDto.getResourceWiseAccessEnum());
	}
}
