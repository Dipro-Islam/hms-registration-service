package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.entity.Department;

public class EmployeeDepartmentTransformService {

	public static EmployeeDepartmentDto mapEmployeeDepartmentDto(EmployeeDepartment employeeDepartment, EmployeeDepartmentDto employeeDepartmentDto){
		return employeeDepartmentDto
				.setId(employeeDepartment.getId())
				//.setDepartment(new DepartmentDto(employeeDepartment.getDepartment().getId()))
				.setDepartmentId(employeeDepartment.getDepartment().getId())
				//.setEmployee(new EmployeeDto(employeeDepartment.getEmployee().getId()))
				.setEmployeePkId(employeeDepartment.getEmployee().getId());
	}
	
	public static EmployeeDepartment mapEmployeeDepartment(EmployeeDepartment employeeDepartment, EmployeeDepartmentDto employeeDepartmentDto){
		return employeeDepartment
				.setId(employeeDepartmentDto.getId())
				.setDepartment(new Department(employeeDepartmentDto.getDepartment().getId()))
				.setDepartmentId(employeeDepartmentDto.getDepartment().getId())
				.setEmployee(new Employee(employeeDepartmentDto.getEmployee().getId()))
				.setEmployeeId(employeeDepartmentDto.getEmployee().getId());
	}
}
