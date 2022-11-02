package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_employee_resource_wise_access",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_reg_employee_resource_wise_access_employeeId_resourceenumkey_resourceId_resourceWiseAccessEnumKey",
						columnNames = {"employeeId", "resourceenumkey", "resourceId", "resourceWiseAccessEnumKey"})
		})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeResourceWiseAccess extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	private String employeeId;

	private String resourceId;

	private String resourceName;

	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnumKey;
	private String resourceEnumValue;

	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnumKey;

	private String resourceWiseAccessEnumValue;

	private Boolean isDefault;

}
