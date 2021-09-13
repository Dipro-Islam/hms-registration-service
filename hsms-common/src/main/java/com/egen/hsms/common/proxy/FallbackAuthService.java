package com.egen.hsms.common.proxy;

import org.springframework.stereotype.Component;

import com.egen.hsms.common.model.SharedResponse;

@Component
public class FallbackAuthService implements AdminServiceProxy{

	@Override
	public SharedResponse modules(String authorizationHeader) {
		// TODO need to implement business logic 
		return new SharedResponse();
	}

}
