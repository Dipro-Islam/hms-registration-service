package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_department_room")
@Getter
@Setter
@ToString
public class DepartmentRoom extends Auditable {
	
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@ManyToOne
	@JoinColumn(name = "department_id")
	private Department department;
	
	@Column(name = "department_id", insertable = false, updatable = false)
	private String departmentId;
	
	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;
	
	@Column(name = "room_id", insertable = false, updatable = false)
	private String roomId;
	
}
