package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigInteger;

@Getter
@Setter
@ToString
public class PatientTicketCounterDto {

    private String patientUid;
    private String patientName;
    private String dob;
    private String age;
    private BigInteger unitPkNo;
    private String mobile1;
    private Double gender;
    private String genderTxt;
    private String presentAddr;
    private String presentDistrict;
}
