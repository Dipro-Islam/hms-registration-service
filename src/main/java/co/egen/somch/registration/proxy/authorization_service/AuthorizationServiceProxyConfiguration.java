package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.interceptor.AuthInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthorizationServiceProxyConfiguration {

	@Bean
	AuthInterceptor authFeign() {
	    return new AuthInterceptor();
	}	

}
