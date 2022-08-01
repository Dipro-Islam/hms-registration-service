package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"employeeResourceAccessId"})
@NoArgsConstructor
public class EmployeeBranchProjection {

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

    private String branchId;
    private String branchName;

    private String resourceWiseAccessEnumKey;
    private String resourceWiseAccessEnumValue;

    @QueryProjection
    public EmployeeBranchProjection(String employeeResourceAccessId, String employeeId, String employeeNcId, String emailPersonal,
                                    String contactNumber, String fullName, String firstName, String lastName, String fatherName,
                                    String motherName, String branchId, String branchName, String resourceWiseAccessEnumKey,
                                    String resourceWiseAccessEnumValue) {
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
        this.branchId = branchId;
        this.branchName = branchName;
        this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
        this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
    }
}
