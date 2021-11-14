package com.egen.hsms.common.proxy;

import com.egen.hsms.common.model.UserBasicInformationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.egen.hsms.common.model.UserAttribute;

@FeignClient(name = "admin-service", fallbackFactory  = AdminServiceFallbackFactory.class,configuration = AdminServiceProxyConfiguration.class)
public interface AdminServiceProxy {
	
	@PutMapping("/v1/admin/user-attr")
	ResponseEntity<Object> updateUserInof(UserAttribute userAttribute);

	@PostMapping("/v1/admin/user")
	ResponseEntity<Object> createNewUser(UserBasicInformationDTO basicInformation);

}
