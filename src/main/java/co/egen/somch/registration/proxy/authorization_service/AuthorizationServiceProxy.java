package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.dto.acl.UserInfoAclDto;
import co.egen.somch.registration.dto.acl.UserInfoAttributeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "authorization-service", fallbackFactory  = AuthorizationServiceFallbackFactory.class,
	configuration = AuthorizationServiceProxyConfiguration.class)
public interface AuthorizationServiceProxy {
	
	@PutMapping("/api/v1/authorization/employee-attribute")
	ResponseEntity<ApiResponse<UserInfoAttributeDto>> updateEmployeeAttribute(UserInfoAttributeDto userInfoAttributeDto);

	@PostMapping("/api/v1/authorization/employee")
	ResponseEntity<ApiResponse<UserInfoAclDto>> addNewEmployeeAcl(UserInfoAclDto userInfoAclDto);

}
