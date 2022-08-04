package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeBranchProjection;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.EmployeeWiseEmployeeProjection;
import co.egen.somch.registration.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-resource-wise-access", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessController {

	private final ApiResponseEntityFactory responseFactory;
	private final EmployeeResourceWiseAccessService employeeResourceWiseAccessService;
	private final EmployeeResourceWiseAccessServiceForBranch employeeResourceWiseAccessServiceForBranch;
	private final EmployeeResourceWiseAccessServiceForDepartment employeeResourceWiseAccessServiceForDepartment;
	private final EmployeeResourceWiseAccessServiceForRoom employeeResourceWiseAccessServiceForRoom;
	private final EmployeeResourceWiseAccessServiceForEmployee employeeResourceWiseAccessServiceForEmployee;

	@PostMapping()
	@PreAuthorize("hasAnyRole('system-admin')")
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
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccessPage(
			@RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
		try {
			if(Objects.nonNull(employeeResourceWiseAccessSearchDto.getPage())) {
				return responseFactory.getResponse(employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessPage(employeeResourceWiseAccessSearchDto));
			} else {
				return responseFactory.getResponse(employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessList(employeeResourceWiseAccessSearchDto));
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}


}
