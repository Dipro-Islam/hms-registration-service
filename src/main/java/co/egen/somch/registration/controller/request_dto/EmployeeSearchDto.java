package co.egen.somch.registration.controller.request_dto;


import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeSearchDto {
    private String id;
    private List<String> idList;
    private List<String> employeeTypeEnumKeyList;
    private String employeeTypeEnumKey;
    private String employeeTypeEnumValue;
    private String employeeNcId;
    private String username;
    private String usernameCic;
    private String name;
    private String contactNumber;
    private List<String> employeeNcIdList;
    private String searchTerm;
    private Boolean systemAdminFlag;
    private String usernameFullNameEmployeeNcIdAutoSearch;
    private Integer page;
    private Integer size = 10;
    private Boolean enabled;
}
