package com.egen.hsms.common.proxy;

import org.springframework.stereotype.Component;

import com.egen.hsms.common.model.SharedResponse;

@Component
public class FallbackAdminService implements AdminServiceProxy{
	

	@Override
	public SharedResponse modules() {
		// TODO need to implement business logic 
		return new SharedResponse();
	}

}
