package com.egen.hsms.common.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import com.egen.hsms.common.model.SharedResponse;

@FeignClient(name = "admin-service",url = "http://127.0.0.1:8091", fallback = FallbackAdminService.class,configuration = AdminServiceProxyConfiguration.class)
public interface AdminServiceProxy {
	
	@GetMapping("/admin/user/groups")
	public SharedResponse updateUserInof();

}
