package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.dto.UserInfoDto;
import co.egen.somch.registration.service.EmployeeService;
import co.egen.somch.registration.service.UserInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.validation.Valid;

@RestController
@RequestMapping(path = "/user-info", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class UserInfoController {
	
	private final UserInfoService userInfoService;
	private final ApiResponseEntityFactory responseFactory;
	
	@PostMapping()
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<ApiResponse<UserInfoDto>> save(@Valid @RequestBody UserInfoDto userInfoDto) {
		try {
			return responseFactory.saveResponse(
				"user info save success", userInfoService.saveUserInfo(userInfoDto));
		} catch (NotFoundException e) {
			log.error("{}", e.getMessage());
			return responseFactory.notFound(e.getMessage());
		} catch (Exception e) {
			log.error("Error in user info save {}", e.getMessage());
			return responseFactory.errorResponse("Error");
		}
	}
	
}
