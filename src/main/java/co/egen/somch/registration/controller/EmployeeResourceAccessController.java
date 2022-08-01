package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeResourceAccessDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.service.EmployeeResourceAccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-resource-access", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceAccessController {

	private final EmployeeResourceAccessService employeeResourceAccessService;
	private final ApiResponseEntityFactory responseFactory;

	@PostMapping()
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<ApiResponse<EmployeeResourceAccessDto>> save(
			@RequestBody EmployeeResourceAccessDto employeeResourceAccessDto) {
		try {
			return responseFactory.saveResponse(
					"employeeResourceAccess save success",
					employeeResourceAccessService.save(employeeResourceAccessDto));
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
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<ApiResponse<Page<EmployeeResourceAccessDto>>> searchEmployeeResourceAccessPage(
			@RequestBody EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		try {
			if(Objects.nonNull(employeeResourceAccessSearchDto.getPage())) {
				return responseFactory.getResponse(employeeResourceAccessService.searchEmployeeResourceAccessPage(employeeResourceAccessSearchDto));
			} else {
				return responseFactory.getResponse(employeeResourceAccessService.searchEmployeeResourceAccessList(employeeResourceAccessSearchDto));
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}






	@GetMapping("/departmentListByCurrentEmployee")
	@PreAuthorize("permitAll")
	public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> departmentListByCurrentEmployee() {
		try {
			return responseFactory.getResponse(employeeResourceAccessService.departmentListByCurrentEmployee());
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/employeeListByDepartmentList")
	@PreAuthorize("permitAll")
	public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> employeeListByDepartmentList(List<String> departmentList) {
		try {
			return responseFactory.getResponse(employeeResourceAccessService.employeeListByDepartmentList(departmentList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/roomListByCurrentEmployee")
	@PreAuthorize("permitAll")
	public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> roomListByCurrentEmployee() {
		try {
			return responseFactory.getResponse(employeeResourceAccessService.roomListByCurrentEmployee());
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}

	@GetMapping("/employeeListByRoomList")
	@PreAuthorize("permitAll")
	public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> employeeListByRoomList(List<String> roomList) {
		try {
			return responseFactory.getResponse(employeeResourceAccessService.employeeListByRoomList(roomList));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchRoom {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}



}
