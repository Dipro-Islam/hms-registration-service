package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.EmployeeWiseEmployeeProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeWiseEmployeeProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForEmployee {

	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final EntityManager entityManager;

	public List<EmployeeWiseEmployeeProjection> employeeListByCurrentEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList){
		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		QEmployee emp1 = new QEmployee("emp1");
		QEmployee empResource2 = new QEmployee("empResource2");


		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(emp1).on(qEmployeeResourceWiseAccess.employeeId.eq(emp1.id))
				.leftJoin(empResource2).on(qEmployeeResourceWiseAccess.resourceId.eq(empResource2.id))
				.where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.EMPLOYEE))
						.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
				);
		List<EmployeeWiseEmployeeProjection> employeeRoomProjectionList = query
				.select(new QEmployeeWiseEmployeeProjection(
						qEmployeeResourceWiseAccess.id,
						emp1.id,
						emp1.employeeNcId,
						emp1.emailPersonal,
						emp1.contactNumber,
						emp1.fullName,
						emp1.firstName,
						emp1.lastName,
						emp1.fatherName,
						emp1.motherName,
						emp1.employeeTypeEnumKey,
						empResource2.id,
						empResource2.employeeNcId,
						empResource2.emailPersonal,
						empResource2.contactNumber,
						empResource2.fullName,
						empResource2.firstName,
						empResource2.lastName,
						empResource2.fatherName,
						empResource2.motherName,
						empResource2.employeeTypeEnumKey,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
				))
				.fetch();
		return employeeRoomProjectionList;

	}


	public Page<EmployeeWiseEmployeeProjection> employeeListByEmployeeList(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto){
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QEmployee qEmployee2 = QEmployee.employee;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qEmployee2).on(qEmployeeResourceWiseAccess.resourceId.eq(qEmployee2.id))
				.where(qEmployeeResourceWiseAccess.resourceId.in(employeeResourceWiseAccessSearchDto.getResourceIdList())
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.EMPLOYEE))
						.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()))
				);
		List<EmployeeWiseEmployeeProjection> employeeRoomProjectionList = query
				.select(new QEmployeeWiseEmployeeProjection(
						qEmployeeResourceWiseAccess.id,
						qEmployee.id,
						qEmployee.employeeNcId,
						qEmployee.emailPersonal,
						qEmployee.contactNumber,
						qEmployee.fullName,
						qEmployee.firstName,
						qEmployee.lastName,
						qEmployee.fatherName,
						qEmployee.motherName,
						qEmployee.employeeTypeEnumKey,
						qEmployee2.id,
						qEmployee2.employeeNcId,
						qEmployee2.emailPersonal,
						qEmployee2.contactNumber,
						qEmployee2.fullName,
						qEmployee2.firstName,
						qEmployee2.lastName,
						qEmployee2.fatherName,
						qEmployee2.motherName,
						qEmployee2.employeeTypeEnumKey,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
				))
				.fetch();

		return new PageImpl<>(employeeRoomProjectionList);
	}
}
