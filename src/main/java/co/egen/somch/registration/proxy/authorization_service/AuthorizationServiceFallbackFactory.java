package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeAclDto;
import co.egen.somch.registration.dto.EmployeeAttributeDto;
import co.egen.somch.registration.entity.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;


@Component
public class AuthorizationServiceFallbackFactory implements FallbackFactory<AuthorizationServiceProxy> {
	
	@Autowired
	private ApiResponseEntityFactory responseFactory;
	
	@Override
	public AuthorizationServiceProxy create(Throwable cause) {
		return new AuthorizationServiceProxy() {
			@Override
			public ResponseEntity<ApiResponse<EmployeeAttributeDto>> updateEmployeeAttribute(EmployeeAttributeDto employeeAttributeDto) {
				return responseFactory.errorResponse("update employee attribute error");
			}

			@Override
			public ResponseEntity<ApiResponse<EmployeeAclDto>> addNewEmployeeAcl(EmployeeAclDto employeeAclDto) {
				return responseFactory.errorResponse("add new employee error");
			}
		};
	}
	
}

