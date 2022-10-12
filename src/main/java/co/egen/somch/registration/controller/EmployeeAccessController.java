package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeAccessDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeAccessSearchDto;
import co.egen.somch.registration.service.EmployeeAccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-access")
@Slf4j
@RequiredArgsConstructor
public class EmployeeAccessController {

	private final EmployeeAccessService employeeAccessService;

	private final ApiResponseEntityFactory responseFactory;

	@PostMapping()
	public ResponseEntity<ApiResponse<EmployeeAccessDto>> save(
			@RequestBody EmployeeAccessDto employeeAccessDto) {
		try {
			return responseFactory.saveResponse("employeeAccess save success",
				employeeAccessService.save(employeeAccessDto));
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
	public ResponseEntity<ApiResponse<Page<EmployeeAccessDto>>> searchEmployeeResourceAccessPage(
			@RequestBody EmployeeAccessSearchDto employeeAccessSearchDto) {
		try {
			if(Objects.nonNull(employeeAccessSearchDto.getPage())) {
				return responseFactory.getResponse(employeeAccessService.searchEmployeeAccessPage(employeeAccessSearchDto));
			}
			return responseFactory.errorResponse("Error: Send page number");
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error in searchDepartment {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}



}
