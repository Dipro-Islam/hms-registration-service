package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class EmployeeRoomProjection {
	private String id;
	
	private String employeeId;
	
	private String emailPersonal;
	private String contactNumber;
	private String fullName;
	private String firstName;
	private String lastName;
	private String fatherName;
	private String motherName;
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;

	private String roomId;
	private String name;
	private String description;
	private Integer capacity;
	private String size;
	private String floorName;
	
	@QueryProjection
	public EmployeeRoomProjection(
		String employeeId, String roomId, String name) {
		this.id = id;
		this.employeeId = employeeId;
		this.emailPersonal = emailPersonal;
		this.contactNumber = contactNumber;
		this.fullName = fullName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.employeeTypeEnumKey = employeeTypeEnumKey;
		this.roomId = roomId;
		this.name = name;
		this.description = description;
		this.capacity = capacity;
		this.size = size;
		this.floorName = floorName;
	}

	//@QueryProjection
	public EmployeeRoomProjection(
		String id, String employeeId, String emailPersonal, String contactNumber, String fullName,
		String firstName, String lastName, String fatherName,
		String motherName,EmployeeTypeEnum employeeTypeEnumKey, String roomId, String name, String description,
		Integer capacity, String size, String floorName) {
		this.id = id;
		this.employeeId = employeeId;
		this.emailPersonal = emailPersonal;
		this.contactNumber = contactNumber;
		this.fullName = fullName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.employeeTypeEnumKey = employeeTypeEnumKey;
		this.roomId = roomId;
		this.name = name;
		this.description = description;
		this.capacity = capacity;
		this.size = size;
		this.floorName = floorName;
	}
}
