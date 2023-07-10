package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class EmployeeStoreProjection {
	private String employeeResourceAccessId;

	private String employeeId;
	private String employeeNcId;
	private String emailPersonal;
	private String contactNumber;
	private String fullName;
	private String firstName;
	private String lastName;
	private String fatherName;
	private String motherName;
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;

	private String storeId;
	private String storeName;

	private String resourceWiseAccessEnumKey;
	private String resourceWiseAccessEnumValue;

	private Boolean isDefault;

	@QueryProjection
	public EmployeeStoreProjection(String employeeResourceAccessId,
																 String employeeId,
																 String employeeNcId,
																 String emailPersonal,
                                 String contactNumber,
																 String fullName,
																 String firstName,
																 String lastName,
																 String fatherName,
                                 String motherName,
																 EmployeeTypeEnum employeeTypeEnumKey,
																 String storeId,
																 String storeName,
                                 String resourceWiseAccessEnumKey,
																 String resourceWiseAccessEnumValue,
																 Boolean isDefault) {
		this.employeeResourceAccessId = employeeResourceAccessId;
		this.employeeId = employeeId;
		this.employeeNcId = employeeNcId;
		this.emailPersonal = emailPersonal;
		this.contactNumber = contactNumber;
		this.fullName = fullName;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.employeeTypeEnumKey = employeeTypeEnumKey;
		this.storeId = storeId;
		this.storeName = storeName;
		this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
		this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
		this.isDefault = isDefault;
	}
}
