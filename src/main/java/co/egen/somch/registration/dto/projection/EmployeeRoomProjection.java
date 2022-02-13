package co.egen.somch.registration.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.validation.constraints.Email;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class EmployeeRoomProjection {
	private String id;

	private String employeeId;
	private String username;
	private String emailPersonal;
	private String contactNumber;
	private String fullName;
	private String firstName;
	private String lastName;
	private String fatherName;
	private String motherName;

	private String roomId;
	private String name;
	private String description;
	private Integer capacity;
	private String size;
	private String floorName;

	@QueryProjection
	public EmployeeRoomProjection(String id, String employeeId, String username,
																String emailPersonal, String contactNumber, String fullName,
																String firstName, String lastName, String fatherName,
																String motherName, String roomId, String name, String description,
																Integer capacity, String size, String floorName) {
		this.id = id;
		this.employeeId = employeeId;
		this.username = username;
		this.emailPersonal = emailPersonal;
		this.contactNumber = contactNumber;
		this.fullName = fullName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.roomId = roomId;
		this.name = name;
		this.description = description;
		this.capacity = capacity;
		this.size = size;
		this.floorName = floorName;
	}
}
