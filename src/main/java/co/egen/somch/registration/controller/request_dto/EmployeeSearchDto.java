package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

import java.util.List;

@Data
public class EmployeeSearchDto {
    private String id;
    private List<String> idList;
    private String employeeTypeEnumKey;
    private String employeeTypeEnumValue;
    private String employeeId;
    private String name;
    private String contactNumber;
    private List<String> employeeIdList;
    private String searchTerm;
    private Integer page;
    private Integer size = 10;
}
