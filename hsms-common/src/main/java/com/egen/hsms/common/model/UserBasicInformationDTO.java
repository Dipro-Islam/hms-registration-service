package com.egen.hsms.common.model;

import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
public class UserBasicInformationDTO {

    private String keycloakUserId;
    private String name;
    private String password;
    private String username;
    private String defaultModuleId;
    private String defaultModuleName;
    private String designation;
    private String mobile;
    private String email;
    private Integer status;
    private List<String> roles;

}
