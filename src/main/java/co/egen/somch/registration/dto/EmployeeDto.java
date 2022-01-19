package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import java.math.BigInteger;

@Getter
@Setter
@ToString
public class EmployeeDto {

    private String id;
    private String personUid;
    private String salutation;
    @NotEmpty
    private String fullName;
    private String fatherName;
    private String motherName;
    private String spouseName;
    private String genderTxt;
    private String maritalTxt;
    private String dob;
    private Integer serviceUnitId;
    private String joinDate;
    private String jobTitle;
    private String jobType;
    private String employeeType;
    private String bloodGroup;
    private String religion;
    private String phoneHome;
    private String phoneMobile;
    private String phoneOffice;
    private String nationality;
    
    private String presentAddress1;
    private String presentAddressDist;
    private String permanentAddress1;
    private String permanentAddressDistrict;
    
    private Double ipdConsultationFee;
    private String degree1;
    private String degree2;
    private String degree3;
    private String degree4;
   
    private String emailPersonal;
    private String emailOfficial;
    private String placeOfBirth;
    private String cardNo;
    
    private Integer status;
    
    private BigInteger profileImageFileId;
    private BigInteger signatureFileId;
}
