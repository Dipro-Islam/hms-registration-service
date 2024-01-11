package co.egen.somch.registration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.CommonsRequestLoggingFilter;


@SpringBootApplication
@EnableFeignClients("co.egen.somch.registration")
@EnableDiscoveryClient
public class RegistrationServiceApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(RegistrationServiceApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

	@Bean
	public CommonsRequestLoggingFilter requestLoggingFilter() {
		CommonsRequestLoggingFilter loggingFilter = new CommonsRequestLoggingFilter();
		loggingFilter.setIncludeClientInfo(true);
		loggingFilter.setIncludeQueryString(true);
		loggingFilter.setIncludePayload(true);
		loggingFilter.setMaxPayloadLength(64000);
		return loggingFilter;
	}

//	@Bean
//	public OpenAPI customOpenAPI() {
//		return new OpenAPI()
//			//.info(new Info().title("My App").version("1.0.0"))
//			// Components section defines Security Scheme "mySecretHeader"
//			.components(new Components()
//				            .addSecuritySchemes("accessTokenSecurityScheme", new SecurityScheme()
//					            .type(SecurityScheme.Type.APIKEY)
//					            .in(SecurityScheme.In.HEADER)
//					            .name("Authorization")
//				            )
//			)
//			// AddSecurityItem section applies created scheme globally
//			.addSecurityItem(new SecurityRequirement().addList("accessTokenSecurityScheme"));
//	}
	
	/*@Bean
	public OperationCustomizer customGlobalHeaders() {
		
		return (Operation operation, HandlerMethod handlerMethod) -> {
			
			Parameter missingParam1 = new Parameter()
				.in(ParameterIn.HEADER.toString())
				.schema(new StringSchema())
				.name("missingParam1")
				.description("header description2")
				.required(true);
			
			Parameter missingParam2 = new Parameter()
				.in(ParameterIn.HEADER.toString())
				.schema(new StringSchema())
				.name("missingParam2")
				.description("header description2")
				.required(true);
			
			operation.addParametersItem(missingParam1);
			operation.addParametersItem(missingParam2);
			
			return operation;
		};
	}*/

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
