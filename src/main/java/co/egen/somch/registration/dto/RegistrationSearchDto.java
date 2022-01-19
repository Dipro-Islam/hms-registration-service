package co.egen.somch.registration.dto;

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
    private String departmentId;
    private String nid;
    private String searchTerm;
    private int page = 0;
    private int size = 10;


}
