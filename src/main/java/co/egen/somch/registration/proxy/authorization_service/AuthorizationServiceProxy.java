package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.registration.dto.EmployeeAclDto;
import co.egen.somch.registration.dto.EmployeeAttributeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "authorization-service", fallbackFactory  = AuthorizationServiceFallbackFactory.class,
	configuration = AuthorizationServiceProxyConfiguration.class)
public interface AuthorizationServiceProxy {
	
	@PutMapping("/api/v1/authorization/employee-attribute")
	ResponseEntity<Object> updateEmployeeAttribute(EmployeeAttributeDto employeeAttributeDto);

	@PostMapping("/api/v1/authorization/employee")
	ResponseEntity<Object> addNewEmployeeAcl(EmployeeAclDto employeeAclDto);

}
