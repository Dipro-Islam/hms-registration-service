package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceWiseAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	
	private String resourceId;

	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnumKey;
	private String resourceEnumValue;

	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnumKey;

	private String resourceWiseAccessEnumValue;
	
	private Integer page;
	private Integer size = 10;
}
