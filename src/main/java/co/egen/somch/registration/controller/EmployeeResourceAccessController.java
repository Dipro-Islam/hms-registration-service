package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.dto.EmployeeResourceAccessDto;
import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.service.EmployeeDepartmentService;
import co.egen.somch.registration.service.EmployeeResourceAccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
	
	
	
}
