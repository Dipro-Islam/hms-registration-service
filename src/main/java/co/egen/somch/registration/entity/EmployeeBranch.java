package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;

@Entity
@Table(name = "reg_employee_branch", uniqueConstraints = {
	@UniqueConstraint(name = "uk_reg_employee_branch_employee_id_", columnNames = {"employee_id", "branch_id"})
})
@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeBranch extends Auditable {
	
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "employee_id", nullable = false)
	private Employee employee;
	
	@Column(name = "employee_id", insertable = false, updatable = false)
	private String employeeId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "branch_id", nullable = false)
	private Branch branch;
	
	@Column(name = "branch_id", insertable = false, updatable = false)
	private String branchId;

	public EmployeeBranch(String id) {
		this.id = id;
	}
}
