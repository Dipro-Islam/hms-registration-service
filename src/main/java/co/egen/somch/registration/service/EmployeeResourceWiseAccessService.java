package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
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
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessService {

	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final EntityManager entityManager;
	private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;

	public EmployeeResourceWiseAccessDto save(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
		EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
				.mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
		EmployeeResourceWiseAccess employeeResourceWiseAccessDb = employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);
		return EmployeeResourceWiseAccessTransformService.mapEmployeeResourceWiseAccessDto(employeeResourceWiseAccessDb);
	}

	public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessPage(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
		Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		Pageable pageable = PageRequest.of(employeeResourceAccessSearchDto.getPage(), employeeResourceAccessSearchDto.getSize(),
				Sort.by("createdDate").descending());
		Page<EmployeeResourceWiseAccess> employeeResourceAccessPage = employeeResourceWiseAccessRepository.findAll(predicate, pageable);
		List<EmployeeResourceWiseAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
				.map(era -> EmployeeResourceWiseAccessTransformService.mapEmployeeResourceWiseAccessDto(era))
				.collect(Collectors.toList());
		return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
	}

	public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessList(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
		Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		Iterable<EmployeeResourceWiseAccess> employeeResourceAccessIterable =  employeeResourceWiseAccessRepository.findAll(predicate);
		List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoList = StreamSupport
				.stream(employeeResourceAccessIterable.spliterator(), true)
				.collect(Collectors.toList()).stream()
				.map(era -> EmployeeResourceWiseAccessTransformService.mapEmployeeResourceWiseAccessDto(era))
				.collect(Collectors.toList());
		return new PageImpl<>(employeeResourceWiseAccessDtoList);
	}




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

	public Page<EmployeeBranchProjection> branchListByCurrentEmployee(){
		String currentEmployeeId=  currentEmployeeProvider.getCurrentEmployee().getUserId();
		final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
		final QEmployee qEmployee = QEmployee.employee;
		final QBranch qBranch = QBranch.branch;

		final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
		query.from(qEmployeeResourceWiseAccess)
				.leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
				.leftJoin(qBranch).on(qEmployeeResourceWiseAccess.resourceId.eq(qBranch.id))
				.where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
						.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.BRANCH))
				);
		List<EmployeeBranchProjection> employeeBranchProjectionList = query
				.select(new QEmployeeBranchProjection(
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
						qBranch.id,
						qBranch.name,
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
						qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
				.fetch();
		return new PageImpl<>(employeeBranchProjectionList);
	}

	public Page<EmployeeBranchProjection> employeeListByBranchList(List<String> branchList) {
		return new PageImpl<>(null);
	}



	// todo move to common
	public static <T> java.util.function.Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor){
		Map<Object, Boolean> map = new ConcurrentHashMap<>();
		return t -> map.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}
}
