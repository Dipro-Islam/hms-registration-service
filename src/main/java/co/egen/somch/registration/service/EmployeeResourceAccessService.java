package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeResourceAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeResourceAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceAccessTransformService;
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
public class EmployeeResourceAccessService {

	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final EntityManager entityManager;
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


	public Page<EmployeeDepartmentProjection> getDepartmentListByCurrentEmployee(){
		return searchEmployeeDepartmentProjectionPage(List.of(currentEmployeeProvider.getCurrentEmployee().getUsername()),List.of());
	}

	public Page<EmployeeDepartmentProjection> searchEmployeeDepartmentProjectionPage(List<String> employeeIdList, List<String> departmentIdList){
		//Predicate predicate = departmentSearch(departmentSearchDto);
		final QEmployeeResourceAccess qEmployeeResourceAccess = QEmployeeResourceAccess.employeeResourceAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;
		final QRoom qRoom = QRoom.room;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceAccess)
				.leftJoin(qRoom)
				.on(qEmployeeResourceAccess.resourceId.eq(qRoom.id));

		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(qEmployeeResourceAccess.id, qEmployee.id, qEmployee.employeeId, qEmployee.emailPersonal,
						qEmployee.contactNumber, qEmployee.fullName, qEmployee.firstName, qEmployee.lastName, qEmployee.fatherName,
						qEmployee.motherName, qDepartment.id, qDepartment.name))
				.fetch();

		return new PageImpl<>(employeeDepartmentProjectionList);
	}

	public Page<EmployeeDepartmentProjection> departmentListByCurrentEmployee(){
		//Predicate predicate = departmentSearch(departmentSearchDto);
		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceAccess qEmployeeResourceAccess = QEmployeeResourceAccess.employeeResourceAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qDepartment).on(qEmployeeResourceAccess.resourceId.eq(qDepartment.id))
				.where(qEmployeeResourceAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceAccess.resourceEnum.eq(ResourceEnum.DEPARTMENT))
						.and(qEmployeeResourceAccess.resourceWiseAccessEnum.eq(ResourceWiseAccessEnum.MEMBER))
				);
		List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
				.select(new QEmployeeDepartmentProjection(qEmployeeResourceAccess.id, qEmployee.id, qEmployee.employeeId, qEmployee.emailPersonal,
						qEmployee.contactNumber, qEmployee.fullName, qEmployee.firstName, qEmployee.lastName, qEmployee.fatherName,
						qEmployee.motherName, qDepartment.id, qDepartment.name))
				.fetch();

		return new PageImpl<>(employeeDepartmentProjectionList);
	}

	public Page<EmployeeRoomProjection> roomListByCurrentEmployee(){
		//Predicate predicate = departmentSearch(departmentSearchDto);
		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceAccess qEmployeeResourceAccess = QEmployeeResourceAccess.employeeResourceAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QDepartment qDepartment = QDepartment.department;
		final QRoom qRoom = QRoom.room;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qRoom).on(qEmployeeResourceAccess.resourceId.eq(qRoom.id))
				.where(qEmployeeResourceAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceAccess.resourceEnum.eq(ResourceEnum.ROOM))
						.and(qEmployeeResourceAccess.resourceWiseAccessEnum.eq(ResourceWiseAccessEnum.MEMBER))
				);
		List<EmployeeRoomProjection> employeeRoomProjectionList = query
				.select(new QEmployeeRoomProjection(
						qEmployeeResourceAccess.id,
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
						qRoom.floorName))
				.fetch();

		return new PageImpl<>(employeeRoomProjectionList);
	}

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

}*/

}
