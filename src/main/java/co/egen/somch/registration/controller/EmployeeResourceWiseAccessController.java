package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.*;
import co.egen.somch.registration.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-resource-wise-access", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessController {

	private final EmployeeResourceWiseAccessService employeeResourceWiseAccessService;
	private final EmployeeResourceWiseAccessServiceForBranch employeeResourceWiseAccessServiceForBranch;
	private final EmployeeResourceWiseAccessServiceForDepartment employeeResourceWiseAccessServiceForDepartment;
	private final EmployeeResourceWiseAccessServiceForRoom employeeResourceWiseAccessServiceForRoom;
	private final EmployeeResourceWiseAccessServiceForEmployee employeeResourceWiseAccessServiceForEmployee;
	private final EmployeeResourceWiseAccessServiceForStore employeeResourceWiseAccessServiceForStore;
	private final ApiResponseEntityFactory responseFactory;

	@PostMapping()
	public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> save(
			@RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
		try {
			return responseFactory.saveResponse(
					"employeeResourceAccess save success",
					employeeResourceWiseAccessService.save(employeeResourceWiseAccessDto));
		} catch (NotFoundException e) {
			log.error("{}", e.getMessage());
			return responseFactory.notFound(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in employeeResourceAccess {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/search")
	public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccessPage(
			@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
		try {
			if(Objects.nonNull(employeeResourceWiseAccessSearchDto.getPage())) {
				return responseFactory.getResponse(
						employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessPage(employeeResourceWiseAccessSearchDto));
			} else {
				return responseFactory.getResponse(
						employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessList(employeeResourceWiseAccessSearchDto));
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}



	@GetMapping("/branchListByCurrentEmployee")
	public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> branchListByCurrentEmployee() {
		try {
			return responseFactory.getResponse(employeeResourceWiseAccessServiceForBranch.branchListByCurrentEmployee());
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchBranch {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/employeeListByBranchList")
	public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> employeeListByBranchList(List<String> branchList) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForBranch.employeeListByBranchList(branchList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchBranch {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/departmentListByCurrentEmployee")
	public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> departmentListByCurrentEmployee() {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForDepartment.departmentListByCurrentEmployee());
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/employeeListByDepartmentList")
	public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> employeeListByDepartmentList(
			List<String> departmentList) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForDepartment.employeeListByDepartmentList(departmentList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/roomListByCurrentEmployee")
	public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> roomListByCurrentEmployee(
			@RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployee(resourceWiseAccessEnumList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/employee-wise-room")
	public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getEmployeeWiseRoom(
			@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
	) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForRoom.getEmployeeWiseRoom(employeeResourceWiseAccessSearchDto));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}


	@PostMapping("/employeeListByCurrentEmployee")
	public ResponseEntity<ApiResponse<List<EmployeeWiseEmployeeProjection>>> employeeListByCurrentEmployee(
			@RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForEmployee.employeeListByCurrentEmployee(resourceWiseAccessEnumList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/employee-wise-employee")
	public ResponseEntity<ApiResponse<Page<EmployeeWiseEmployeeProjection>>> getEmployeeWiseEmployee(
			@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
	) {
		try {
			return responseFactory.getResponse(
					employeeResourceWiseAccessServiceForEmployee.employeeListByEmployeeList(employeeResourceWiseAccessSearchDto));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/storeListByCurrentEmployee")
	public ResponseEntity<ApiResponse<List<EmployeeStoreProjection>>> storeListByCurrentEmployee(
					@RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
		try {
			return responseFactory.getResponse(
							employeeResourceWiseAccessServiceForStore.storeListByCurrentEmployee(resourceWiseAccessEnumList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchStore {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@PostMapping("/employee-wise-store")
	public ResponseEntity<ApiResponse<Page<EmployeeStoreProjection>>> getEmployeeWiseStore(
					@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
	) {
		try {
			return responseFactory.getResponse(
							employeeResourceWiseAccessServiceForStore.getEmployeeWiseStore(employeeResourceWiseAccessSearchDto));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchStore {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}
}
