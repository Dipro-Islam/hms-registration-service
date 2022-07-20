package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.ResourceEnum;
import co.egen.somch.registration.enums.ResourceWiseAccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceAccessDto {
	
	private String id;
	
	private String employeeId;
	
	private String resourceId;
	
	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnum;
	
	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnum;
	
	
}
