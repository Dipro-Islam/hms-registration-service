package co.egen.somch.registration.dto;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Set;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeAttributeDto {
	
	private String keycloakUserId;
	private String emailAddress;
	private Set<String> serviceUnit;
	private Set<String> rooms;
	private Set<String> hospital;
	
}
