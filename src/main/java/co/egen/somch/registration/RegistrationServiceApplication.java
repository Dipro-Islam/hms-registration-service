package co.egen.somch.registration;

import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.method.HandlerMethod;

import java.security.SecureRandom;


@SpringBootApplication
@EnableFeignClients("co.egen.somch.registration")
@EnableDiscoveryClient
public class RegistrationServiceApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(RegistrationServiceApplication.class, args);
	}
	
	
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
			//.info(new Info().title("My App").version("1.0.0"))
			// Components section defines Security Scheme "mySecretHeader"
			.components(new Components()
				            .addSecuritySchemes("accessTokenSecurityScheme", new SecurityScheme()
					            .type(SecurityScheme.Type.APIKEY)
					            .in(SecurityScheme.In.HEADER)
					            .name("Authorization")
				            )
			)
			// AddSecurityItem section applies created scheme globally
			.addSecurityItem(new SecurityRequirement().addList("accessTokenSecurityScheme"));
	}
	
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
	
	
}
