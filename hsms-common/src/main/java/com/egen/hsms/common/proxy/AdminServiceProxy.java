package com.egen.hsms.common.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import com.egen.hsms.common.model.SharedResponse;

@FeignClient(name = "admin-service", fallback = FallbackAuthService.class)
public interface AdminServiceProxy {
	
	@GetMapping("/admin/user/groups")
    public SharedResponse modules(@RequestHeader(value = "Authorization", required = true) String authorizationHeader);

}
