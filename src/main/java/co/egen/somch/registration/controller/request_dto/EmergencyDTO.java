package co.egen.somch.registration.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmergencyDTO {
    private String id;
    private String patientRegId;
    private String patientName;
    private String dob;
    private Integer age;
    private String genderName;
    private String bloodGroupName;
    private String nationalId;
    private String maritalStatusName;
    private String phoneNumber;
    private String presentAddressDistrict;
    private String presentAddress;
    private Long permanentDistrict;
    private String permanentAddress;
}
