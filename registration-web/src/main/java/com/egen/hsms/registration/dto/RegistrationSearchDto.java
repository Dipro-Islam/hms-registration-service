package com.egen.hsms.registration.dto;

import lombok.Data;

@Data
public class RegistrationSearchDto {

    private String startDate;
    private String endDate;
    private String registrationNo;
    private String phone;
    private String bloodGroup;
    private Long departmentId;
    private String nid;


}
