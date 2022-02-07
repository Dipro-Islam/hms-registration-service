package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.EmployeeTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Email;
import java.math.BigInteger;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class EmployeeDto {

    private String id;
    private String personUid;

    private String keycloakEmployeeId;
    private String username;
    @Email
    private String email;
    private String designation;
    private String salutation;
    private String fullName;
    private String firstName;
    private String lastName;
    private String fatherName;
    private String motherName;
    private String spouseName;
    private String genderName;
    private String genderId;
    private String maritalTxt;
    private String maritalId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate joinDate;

    private Long jobTitleId;
    private String jobTitle;
    private String jobType;

    private EmployeeTypeEnum employeeTypeEnumKey;
    private String employeeTypeEnumValue;

    private String bloodGroup;
    private String bloodGroupId;
    private String religion;
    private String religionId;

    private String phoneHome;
    private String phoneMobile;
    private String phoneOffice;
    private String nationality;

    private String presentAddress1;
    private String presentAddress2;
    private String presentAddress3;
    private String presentAddressPost;
    private String presentAddressDist;
    private String presentAddressCountry;
    private String presentCareOfAddress;

    private String permanentAddress1;
    private String permanentAddress2;
    private String permanentAddress3;
    private String permanentAddressDistrict;
    private String permanentAddressPost;
    private String permanentAddressCountry;

    private String preferredAddress;
    private Integer referralInd;
    private Integer reportingInd;
    private Integer wsInd;
    private String repType;
    private Integer intExtInd;
    private Integer opdConsultationInd;
    private Integer opdAppointmentPol;
    private Integer opdConfeecollPol;
    private Integer opdConsultationFee;
    private Integer avgDurationMin;
    private Integer avgLoadPerDay;
    private Integer blockLoad;
    private Integer ipdConsultationInd;
    private Integer ermConsultationInd;
    private Integer primaryDoctorInd;
    private Integer dutyDoctorInd;
    private Integer anaestesiologisInd;
    private Integer nurseInd;
    private Integer sampleCollInd;
    private Integer surgeonInd;
    private Long specializationId;
    private Long roomNo;
    private Double ipdConsultationFee;
    private Double emrConsultationFee;
    private Double dayCareConsultationFee;
    private Double opdConsultationFeeFl;
    private Double opdConsultationFeeRp;
    private Double opdConsultationPeriod;
    private Double daycareInd;
    private Double opdConsultationFeeStaff;
    private Double offdayRemarks;
    private Double doctorSignature;
    private Double qualification;
    private String degree1;
    private String degree2;
    private String degree3;
    private String degree4;
    private String remarks;
    private String emailPersonal;
    private String emailOfficial;
    private String passportNo;
    private Double reportingTo;
    private String drivingLicenceNo;
    private String tinNo;
    private String ssNo;
    private String faxNo;
    private String peCareOfAddress;
    private String placeOfBirth;
    private String cardNo;
    private String referralNotTaken;
    private Double actIpdConsultationFee;
    private Integer dueAllowed;
    private Integer docComInd;
    private Double docComPct;
    private String docLicenceNo;

    private BigInteger profileImageFileId;
    private BigInteger signatureFileId;

    public EmployeeDto(String id) {
        this.id = id;
    }
}
