package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.entity.DepartmentRoom;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.*;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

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

	public Page<EmployeeRoomProjection> getEmployeeWiseRoom(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto){
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QRoom qRoom = QRoom.room;

		BooleanBuilder whereCondition = new BooleanBuilder();
		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

		if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getEmployeeIdList())) {
			whereCondition.and(qEmployeeResourceWiseAccess.employeeId.in(employeeResourceWiseAccessSearchDto.getEmployeeIdList()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
			whereCondition.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
		}

		if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceIdList())) {
			whereCondition.and(qEmployeeResourceWiseAccess.resourceId.in(employeeResourceWiseAccessSearchDto.getResourceIdList()));
		}
		if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList())) {
			whereCondition.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()));
		}
		whereCondition.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.ROOM));

		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qRoom).on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id))
				.where( whereCondition );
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
