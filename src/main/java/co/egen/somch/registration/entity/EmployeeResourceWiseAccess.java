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
						columnNames = {"employee_id", "resource_enum_key", "resource_id", "resource_wise_access_enum_key"})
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

	@Column(name = "employee_id", nullable = false)
	private String employeeId;

	@Column(name = "resource_id", nullable = false)
	private String resourceId;

	@Column(name = "resource_name", nullable = false)
	private String resourceName;

	@Column(name = "resource_enum_key", nullable = false)
	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnumKey;

	@Column(name = "resource_enum_value", nullable = false)
	private String resourceEnumValue;

	@Column(name = "resource_wise_access_enum_key", nullable = false)
	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnumKey;

	@Column(name = "resource_wise_access_enum_value", nullable = false)
	private String resourceWiseAccessEnumValue;

	@Column(name = "is_default")
	private Boolean isDefault;

	public EmployeeResourceWiseAccess(String id) {
		this.id = id;
	}
}
