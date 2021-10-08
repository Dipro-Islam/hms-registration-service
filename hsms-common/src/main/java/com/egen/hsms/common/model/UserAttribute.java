package com.egen.hsms.common.model;

import java.util.List;
import java.util.Set;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class UserAttribute {

    private String keycloakUserId;
    private String emailAddress;
    private Set<String> serviceUnit;
    private Set<String> rooms;
    private Set<String> hospital;
    
}
