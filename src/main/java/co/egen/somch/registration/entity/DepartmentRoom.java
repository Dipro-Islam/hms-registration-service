package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_department_room",
  uniqueConstraints = {
  @UniqueConstraint(name = "uk_reg_department_room_department_id_room_id", columnNames = {"department_id", "room_id"})
})
@Getter
@Setter
@Accessors(chain = true)
public class DepartmentRoom extends Auditable {
	
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "department_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_department_department_id"))
	private Department department;
	
	@Column(name = "department_id", insertable = false, updatable = false)
	private String departmentId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "room_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_department_room_room_id"))
	private Room room;
	
	@Column(name = "room_id", insertable = false, updatable = false)
	private String roomId;
	
}
