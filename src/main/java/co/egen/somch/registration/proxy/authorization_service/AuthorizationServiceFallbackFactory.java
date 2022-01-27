package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeAclDto;
import co.egen.somch.registration.dto.EmployeeAttributeDto;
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
			public ResponseEntity<Object> updateEmployeeAttribute(EmployeeAttributeDto employeeAttributeDto) {
				return responseFactory.errorResponse("Authorization-service ERROR", new Exception(cause));
			}

			@Override
			public ResponseEntity<Object> addNewEmployeeAcl(EmployeeAclDto employeeAclDto) {
				return responseFactory.errorResponse("Authorization-service ERROR", new Exception(cause));
			}
		};
	}
	
}

