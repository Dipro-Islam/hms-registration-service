package co.egen.somch.registration.entity;

import co.egen.somch.registration.enums.ResourceEnum;
import co.egen.somch.registration.enums.ResourceWiseAccessEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "reg_employee-resource-access")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeResourceAccess extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	private String employeeId;
	
	
	private String resourceId;
	
	@Enumerated(EnumType.STRING)
	private ResourceEnum resourceEnum;
	
	@Enumerated(EnumType.STRING)
	private ResourceWiseAccessEnum resourceWiseAccessEnum;
	
}
