package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.dto.acl.UserInfoAttributeDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.Set;

@Service
@Transactional
@Slf4j
public class AuthorizationServiceProxyImpl {
	
	private final AuthorizationServiceProxy authorizationServiceProxy;

	@Autowired
	public AuthorizationServiceProxyImpl(AuthorizationServiceProxy authorizationServiceProxy) {
		this.authorizationServiceProxy = authorizationServiceProxy;
	}
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	private void updateEmployeeAttribute(UserInfoAttributeDto userInfoAttributeDto) {
		Set<String> roomstr = Set.of("101", "102");
		userInfoAttributeDto.setEmailAddress("");
		userInfoAttributeDto.setKeycloakUserId(userInfoAttributeDto.getKeycloakUserId());
		userInfoAttributeDto.setRoomIdList(roomstr);
		ResponseEntity<ApiResponse<UserInfoAttributeDto>> res =
			authorizationServiceProxy.updateEmployeeAttribute(userInfoAttributeDto);
		System.out.println(res.getBody().getData().getEmailAddress());
	}
	
}
