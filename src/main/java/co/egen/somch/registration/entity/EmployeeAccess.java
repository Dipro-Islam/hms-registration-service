package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.AccessEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "reg_employee_access")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeAccess extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	private String employeeId;

	@Enumerated(EnumType.STRING)
	private AccessEnum accessEnumKey;
	private String accessEnumValue;
	
}
