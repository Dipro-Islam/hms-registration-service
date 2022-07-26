package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeResourceAccessDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.entity.EmployeeResourceAccess;
import co.egen.somch.registration.repository.EmployeeResourceAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeResourceAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceAccessTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceAccessService {
	
	private final EmployeeResourceAccessRepository employeeResourceAccessRepository;
	
	public EmployeeResourceAccessDto save(EmployeeResourceAccessDto employeeResourceAccessDto) {
		EmployeeResourceAccess employeeResourceAccess= EmployeeResourceAccessTransformService.mapEmployeeResourceAccess(employeeResourceAccessDto);
		EmployeeResourceAccess employeeResourceAccessDb = employeeResourceAccessRepository.save(employeeResourceAccess);
		return EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(employeeResourceAccessDb);
	}

	public Page<EmployeeResourceAccessDto> searchEmployeeResourceAccessPage(EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		Predicate predicate = EmployeeResourceAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		Pageable pageable = PageRequest.of(employeeResourceAccessSearchDto.getPage(), employeeResourceAccessSearchDto.getSize(),
		                                   Sort.by("createdDate").descending());
		Page<EmployeeResourceAccess> employeeResourceAccessPage = employeeResourceAccessRepository.findAll(predicate, pageable);
		List<EmployeeResourceAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
			.map(era -> EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(era))
			.collect(Collectors.toList());
		return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
	}

	public Page<EmployeeResourceAccessDto> searchEmployeeResourceAccessList(EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		Predicate predicate = EmployeeResourceAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		Iterable<EmployeeResourceAccess> employeeResourceAccessIterable =  employeeResourceAccessRepository.findAll(predicate);
		List<EmployeeResourceAccessDto> employeeResourceAccessDtoList = StreamSupport
			.stream(employeeResourceAccessIterable.spliterator(), true)
			.collect(Collectors.toList()).stream()
			.map(era -> EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(era))
			.collect(Collectors.toList());
		return new PageImpl<>(employeeResourceAccessDtoList);
	}


	/*public List<DepartmentDto> getDepartmentIdListByEmployeeIdAndType(String employeeId, String employeeType) {
		entityValidationService.validateEmployeeByIdAndType(employeeId, employeeType);
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final JPAQuery<EmployeeResourceAccess> query = new JPAQuery<>(entityManager);
		return query.from(ed)
				.leftJoin(ed.department, d)
				.where(
						ed.enabled.eq(true)
								.and(ed.employeeId.eq(employeeId))
								.and(ed.employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)))
				)
				.fetch()
				.stream()
				.map(edp -> {var departmentDto = new DepartmentDto();
					BeanUtils.copyProperties(edp.getDepartment(), departmentDto);return departmentDto;})
				.collect(Collectors.toList());
	}

	public List<DepartmentDto> getDepartmentListByCurrentEmployee(DepartmentSearchDto departmentSearchDto) {
		String employeeId = currentEmployeeProvider.getCurrentEmployee().getUserId();
		Predicate predicate = departmentSearch(departmentSearchDto);
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);

		var resultList = query.from(ed)
				.leftJoin(ed.department, d).fetchJoin()
				.where(ed.enabled.eq(true).and(ed.employeeId.eq(employeeId)).and(predicate)).fetch();

		return resultList.stream().map(edp -> {String id = edp.getDepartmentId();
			return mapDepartmentDto(findDepartmentById(id), new DepartmentDto());
		}).collect(Collectors.toList());
	}


	public Page<RoomEmployeeProjection> getDepartmentEmployeeRoomSearchPage(
			RoomEmployeeSearchDto derSearchDto ) {
		final QEmployeeDepartment employeeDepartment = QEmployeeDepartment.employeeDepartment;
		final QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
		final QRoom room = QRoom.room;
		final QEmployee employee = QEmployee.employee;

		Predicate predicateWhereCondition = RoomEmployeePredicateService.departmentEmployeeRoomPredicateSearch(derSearchDto);
		Pageable pageable = PageRequest.of(derSearchDto.getPage(), derSearchDto.getSize());

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(room)
				.leftJoin(room.employeeRoomList,employeeRoom)
				.leftJoin(employeeRoom.employee,employee)
				.where(predicateWhereCondition)
				.limit(pageable.getPageSize())
				.offset(pageable.getOffset());

		List<RoomEmployeeProjection> roomEmployeeProjectionList = query
				.select(
						new QRoomEmployeeProjection(room.id, room.name, employee.id, employee.fullName)
				)
				.fetch();

		return new PageImpl<>(roomEmployeeProjectionList, pageable, query.fetchCount());
	}*/

  /*public Page<RoomEmployeeProjection> getDepartmentEmployeeRoomSearchList(
      RoomEmployeeSearchDto derSearchDto
  ) {

    final QDepartmentRoom departmentRoom = QDepartmentRoom.departmentRoom;
    final QEmployeeDepartment employeeDepartment = QEmployeeDepartment.employeeDepartment;
    final QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
    final QRoom room = QRoom.room;
    final QDepartment department = QDepartment.department;
    final QEmployee employee = QEmployee.employee;

    Predicate predicateWhereCondition = RoomEmployeePredicateService.departmentEmployeeRoomPredicateSearch(derSearchDto);

    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    List<RoomEmployeeProjection> departmentRoomEmployeeProjectionList = query.from(departmentRoom)
        .innerJoin(departmentRoom.room, room)
        .innerJoin(departmentRoom.department, department)
        .leftJoin(employeeRoom).on(employeeRoom.roomId.eq(departmentRoom.roomId))
        .leftJoin(employeeDepartment).on(employeeDepartment.departmentId.eq(departmentRoom.departmentId))
        .innerJoin(employeeRoom.employee, employee)
        .where(predicateWhereCondition)
        .select(
            new QDepartmentEmployeeRoomProjection(
                departmentRoom.id, employeeDepartment.id, employeeRoom.id,
                department.id, department.name,
                employee.id, employee.employeeId, employee.email,employee.emailPersonal,employee.emailOfficial,
                employee.contactNumber, employee.fullName, employee.firstName, employee.lastName, employee.fatherName,
                employee.motherName,employee.employeeTypeEnumKey,employee.employeeTypeEnumValue,
                room.id, room.name, room.description, room.capacity, room.size, room.floorName
            )
        )
        .fetch();

    return new PageImpl<>(departmentRoomEmployeeProjectionList);
  }*/


	/*public EmployeeDepartmentProjection getEmployeeDepartmentById(String id) {
		entityValidationService.validateEmployeeDepartment(id);
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final QEmployee e = QEmployee.employee;
		final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
		return query.from(ed)
				.leftJoin(ed.employee, e)
				.leftJoin(ed.department, d)
				.where(ed.enabled.eq(true).and(ed.id.eq(id)))
				.select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
						e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
						e.motherName, d.id, d.name))
				.fetchFirst();
	}


	public Page<EmployeeDepartmentProjection> getAllEmployeeDepartmentPage(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final QEmployee e = QEmployee.employee;
		Predicate predicate = employeeDepartmentSearch(employeeDepartmentSearchDto);
		Pageable pageable = PageRequest.of(employeeDepartmentSearchDto.getPage(), employeeDepartmentSearchDto.getSize());
		final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
						e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
						e.motherName, d.id, d.name))
				.from(ed)
				.leftJoin(ed.employee, e)
				.leftJoin(ed.department, d)
				.where(predicate)
				.orderBy(ed.createdBy.desc())
				.limit(pageable.getPageSize())
				.offset(pageable.getOffset())
				.fetch();
		return new PageImpl<>(employeeDepartmentProjectionList, pageable, query.fetchCount());
	}

	public Page<EmployeeDepartmentProjection> getAllEmployeeDepartmentList(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final QEmployee e = QEmployee.employee;
		Predicate predicate = employeeDepartmentSearch(employeeDepartmentSearchDto);
		final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
						e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
						e.motherName, d.id, d.name))
				.from(ed)
				.leftJoin(ed.employee, e)
				.leftJoin(ed.department, d)
				.where(predicate)
				.orderBy(ed.createdBy.desc())
				.fetch();
		return new PageImpl<>(employeeDepartmentProjectionList);
	}

	public List<EmployeeDepartmentProjection> getByLoggedInEmployeeId() {
		String employeeId = currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
		final QDepartment d = QDepartment.department;
		final QEmployee e = QEmployee.employee;
		final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
		return query.from(ed)
				.leftJoin(ed.employee, e)
				.leftJoin(ed.department, d)
				.where(
						ed.enabled.eq(true)
								.and(ed.employeeId.eq(employeeId))
				)
				.orderBy(ed.createdBy.desc())
				.select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
						e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
						e.motherName, d.id, d.name))
				.fetch();
	}*/
	
}
