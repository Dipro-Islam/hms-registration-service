package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForRoom {

    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final EntityManager entityManager;
    private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;


    public List<EmployeeRoomProjection> roomListByCurrentEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {

        String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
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
                        qEmployee.employeeNcId,
                        qEmployee.emailPersonal,
                        qEmployee.contactNumber,
                        qEmployee.fullName,
                        qEmployee.firstName,
                        qEmployee.lastName,
                        qEmployee.fatherName,
                        qEmployee.motherName,
                        qEmployee.employeeTypeEnumKey,
                        qEmployee.specialityList,
                        qRoom.id,
                        qRoom.name,
                        qRoom.description,
                        qRoom.capacity,
                        qRoom.roomSize,
                        qRoom.floorName,
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
                .fetch();
    }

    public Page<EmployeeRoomProjection> getEmployeeWiseRoom(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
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
                .where(whereCondition);
        List<EmployeeRoomProjection> employeeRoomProjectionList = query
                .select(new QEmployeeRoomProjection(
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
                        qEmployee.specialityList,
                        qRoom.id,
                        qRoom.name,
                        qRoom.description,
                        qRoom.capacity,
                        qRoom.roomSize,
                        qRoom.floorName,
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
                ))
                .fetch();

        return new PageImpl<>(employeeRoomProjectionList);
    }

    public List<EmployeeRoomProjection> roomListByCurrentEmployeeAndDepartment(RoomAccessSearchDto roomAccessSearchDto) {

        String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
        final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
        final QEmployee qEmployee = QEmployee.employee;
        final QDepartment qDepartment = QDepartment.department;
        final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
        final QRoom qRoom = QRoom.room;

        final JPAQuery<DepartmentRoom> queryDR = new JPAQuery<>(entityManager);
        List<DepartmentRoom> departmentRoomList = queryDR.from(qDepartmentRoom)
                .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
                .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
                .where(qDepartment.id.in(roomAccessSearchDto.getDepartmentIdList()))
                .fetch();
        var departmentRoomMap = departmentRoomList.stream().collect(Collectors.toMap(departmentRoom -> departmentRoom.getRoomId(), departmentRoom -> departmentRoom));

        final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
        query.from(qEmployeeResourceWiseAccess)
                .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
                .leftJoin(qRoom).on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id))
                .where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
                        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.ROOM))
                        .and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(roomAccessSearchDto.getResourceWiseAccessEnumList()))
                        .and(qEmployeeResourceWiseAccess.enabled.eq(true))
                );

        return query
                .select(new QEmployeeRoomProjection(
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
                        qEmployee.specialityList,
                        qRoom.id,
                        qRoom.name,
                        qRoom.description,
                        qRoom.capacity,
                        qRoom.roomSize,
                        qRoom.floorName,
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
                        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
                .fetch().stream().filter(employeeRoomProjection -> departmentRoomMap.containsKey(employeeRoomProjection.getRoomId())).collect(Collectors.toList());
    }
}
