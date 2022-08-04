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
public class EmployeeResourceWiseAccessServiceForRoom {

	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final EntityManager entityManager;
	private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;


	public List<EmployeeRoomProjection> roomListByCurrentEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList){

		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;
		final QRoom qRoom = QRoom.room;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qRoom).on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id))
				.where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.ROOM))
						.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
				);

		return query
				.select(new QEmployeeRoomProjection(
						qEmployeeResourceWiseAccess.id,
						qEmployee.id,
						qEmployee.employeeId,
						qEmployee.emailPersonal,
						qEmployee.contactNumber,
						qEmployee.fullName,
						qEmployee.firstName,
						qEmployee.lastName,
						qEmployee.fatherName,
						qEmployee.motherName,
						qEmployee.employeeTypeEnumKey,
						qRoom.id,
						qRoom.name,
						qRoom.description,
						qRoom.capacity,
						qRoom.size,
						qRoom.floorName,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
				.fetch();
	}

	public Page<EmployeeRoomProjection> employeeListByRoomList(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto){
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QRoom qRoom = QRoom.room;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qRoom).on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id))
				.where(qEmployeeResourceWiseAccess.resourceId.in(employeeResourceWiseAccessSearchDto.getResourceIdList())
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.ROOM))
						.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()))
				);
		List<EmployeeRoomProjection> employeeRoomProjectionList = query
				.select(new QEmployeeRoomProjection(
						qEmployeeResourceWiseAccess.id,
						qEmployee.id,
						qEmployee.employeeId,
						qEmployee.emailPersonal,
						qEmployee.contactNumber,
						qEmployee.fullName,
						qEmployee.firstName,
						qEmployee.lastName,
						qEmployee.fatherName,
						qEmployee.motherName,
						qEmployee.employeeTypeEnumKey,
						qRoom.id,
						qRoom.name,
						qRoom.description,
						qRoom.capacity,
						qRoom.size,
						qRoom.floorName,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
				))
				.fetch();

		/*List<EmployeeDto> employeeDtoList=employeeRoomProjectionList
				.parallelStream()
				.filter( distinctByKey(itm -> itm.getEmployeeId()) )
				.map(itm -> new EmployeeDto()
						.setId(itm.getEmployeeId())
						.setEmployeeId(itm.getEmployeeNcId())
						.setEmailPersonal(itm.getEmailPersonal())
						.setContactNumber(itm.getContactNumber())
						.setFullName(itm.getFullName())
						.setFirstName(itm.getFirstName())
						.setLastName(itm.getLastName())
						.setFatherName(itm.getFatherName())
						.setMotherName(itm.getMotherName())
						.setEmployeeTypeEnumKey(itm.getEmployeeTypeEnumKey()))
				.collect(Collectors.toList());*/

		return new PageImpl<>(employeeRoomProjectionList);
	}


}
