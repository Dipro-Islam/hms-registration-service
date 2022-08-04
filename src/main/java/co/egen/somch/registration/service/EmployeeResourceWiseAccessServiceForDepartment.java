package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.*;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceWiseAccessTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForDepartment {

	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final EntityManager entityManager;
	private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;


	public Page<EmployeeDepartmentProjection> getDepartmentListByCurrentEmployee(){
		return searchEmployeeDepartmentProjectionPage(List.of(currentEmployeeProvider.getCurrentEmployee().getUsername()),List.of());
	}

	public Page<EmployeeDepartmentProjection> searchEmployeeDepartmentProjectionPage(List<String> employeeIdList, List<String> departmentIdList){
		//Predicate predicate = departmentSearch(departmentSearchDto);
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;
		final QRoom qRoom = QRoom.room;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qRoom)
				.on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id));

		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(qEmployeeResourceWiseAccess.id, qEmployee.id, qEmployee.employeeId,
						qEmployee.emailPersonal, qEmployee.contactNumber, qEmployee.fullName, qEmployee.firstName,
						qEmployee.lastName, qEmployee.fatherName, qEmployee.motherName, qDepartment.id, qDepartment.name,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
				.fetch();

		return new PageImpl<>(employeeDepartmentProjectionList);
	}


	public List<EmployeeDepartmentProjection> departmentListByCurrentEmployee(){
		//Predicate predicate = departmentSearch(departmentSearchDto);
		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
				.where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.DEPARTMENT))
				);
		return  query.select(new QEmployeeDepartmentProjection(qEmployeeResourceWiseAccess.id, qEmployee.id, qEmployee.employeeId, qEmployee.emailPersonal,
						qEmployee.contactNumber, qEmployee.fullName, qEmployee.firstName, qEmployee.lastName, qEmployee.fatherName,
						qEmployee.motherName, qDepartment.id, qDepartment.name,		qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
				.fetch();

	}

	public Page<EmployeeDepartmentProjection> employeeListByDepartmentList(List<String> departmentList){
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
				.where(qEmployeeResourceWiseAccess.resourceId.in(departmentList)
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.DEPARTMENT))
				);
		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(qEmployeeResourceWiseAccess.id, qEmployee.id, qEmployee.employeeId, qEmployee.emailPersonal,
						qEmployee.contactNumber, qEmployee.fullName, qEmployee.firstName, qEmployee.lastName, qEmployee.fatherName,
						qEmployee.motherName, qDepartment.id, qDepartment.name,		qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
				.fetch();

		return new PageImpl<>(employeeDepartmentProjectionList);
	}



}
