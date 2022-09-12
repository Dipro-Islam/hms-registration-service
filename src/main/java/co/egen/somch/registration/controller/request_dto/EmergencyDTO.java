package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmergencyDTO {
    private String id;
    private String patientRegId;
    private String patientName;
    private String dob;
    private Integer ageInDay;
    private Integer ageInMonth;
    private Integer ageInYear;
    private String genderName;
    private String bloodGroupName;
    private String nationalId;
    private String maritalStatusName;
    private String phoneNumber;
    private String presentAddressDistrict;
    private String presentAddress;
    private String permanentDistrict; // Long
    private String permanentAddress;
    private String division;          // Long
    private String upazila;           // Long
    private String thana;             // Long
}
