package co.egen.somch.registration.dto.projection;

import co.egen.somch.registration.enums.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class DepartmentEmployeeRoomProjection {
	private String departmentRoomPkId;
	private String employeeDepartmentPkId;
	private String employeeRoomPkId;

  //department
	private String departmentId;
	private String departmentName;

  //employee
  private String employeePkId;
  private String employeeId;
  private String email;
  private String emailPersonal;
  private String emailOfficial;
  private String contactNumber;
  private String fullName;
  private String firstName;
  private String lastName;
  private String fatherName;
  private String motherName;
  private EmployeeTypeEnum employeeTypeEnumKey;
  private String employeeTypeEnumValue;

  //room
	private String roomId;
	private String roomName;
	private String description;
	private Integer capacity;
	private String size;
	private String floorName;


  @QueryProjection
  public DepartmentEmployeeRoomProjection(
    String departmentRoomPkId, String employeeDepartmentPkId, String employeeRoomPkId,
    String departmentId, String departmentName,
    String employeePkId, String employeeId, String email, String emailPersonal, String emailOfficial,
    String contactNumber, String fullName, String firstName, String lastName, String fatherName,
    String motherName, EmployeeTypeEnum employeeTypeEnumKey, String employeeTypeEnumValue,
    String roomId, String roomName, String description, Integer capacity, String size, String floorName) {

    this.departmentRoomPkId = departmentRoomPkId;
    this.employeeDepartmentPkId = employeeDepartmentPkId;
    this.employeeRoomPkId = employeeRoomPkId;

    this.departmentId = departmentId;
    this.departmentName = departmentName;

    this.employeePkId = employeePkId;
    this.employeeId = employeeId;
    this.email = email;
    this.emailPersonal = emailPersonal;
    this.emailOfficial = emailOfficial;
    this.contactNumber = contactNumber;
    this.fullName = fullName;
    this.firstName = firstName;
    this.lastName = lastName;
    this.fatherName = fatherName;
    this.motherName = motherName;
    this.employeeTypeEnumKey = employeeTypeEnumKey;
    this.employeeTypeEnumValue = employeeTypeEnumValue;

    this.roomId = roomId;
    this.roomName = roomName;
    this.description = description;
    this.capacity = capacity;
    this.size = size;
    this.floorName = floorName;
  }
}
