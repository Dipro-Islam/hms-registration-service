package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceWiseAccessSearchDto {
	
	private String searchTerm;
	
	private String employeeId;
	private List<String> employeeIdList;

	private String resourceId;
	private List<String> resourceIdList;

	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnumKey;
	private String resourceEnumValue;

	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnumKey;
	private List<ResourceWiseAccessEnum> resourceWiseAccessEnumKeyList;

	private String resourceWiseAccessEnumValue;
	
	private Integer page;
	private Integer size = 10;
}
