package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.acl.UserInfoAclDto;
import co.egen.somch.registration.dto.acl.UserInfoAttributeDto;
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
			public ResponseEntity<ApiResponse<UserInfoAttributeDto>> updateEmployeeAttribute(
				UserInfoAttributeDto userInfoAttributeDto) {
				return responseFactory.errorResponse("update employee attribute error");
			}

			@Override
			public ResponseEntity<ApiResponse<UserInfoAclDto>> addNewEmployeeAcl(UserInfoAclDto userInfoAclDto) {
				return responseFactory.errorResponse("add new employee error");
			}
		};
	}
	
}

