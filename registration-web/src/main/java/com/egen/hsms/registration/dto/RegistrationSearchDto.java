package com.egen.hsms.registration.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class RegistrationSearchDto {

    private String startDate;
    private String endDate;
    private String registrationNo;
    private String phone;
    private String bloodGroup;
    private Long departmentId;
    private String nid;
    private String searchTerm;
    private int page = 0;
    private int size = 10;


}
