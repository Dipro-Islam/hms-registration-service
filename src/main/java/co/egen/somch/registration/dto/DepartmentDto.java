package co.egen.somch.registration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class DepartmentDto {
    
    private String id;
    private String departmentParentId;
    
    @NotEmpty
    private String name;
    
    private Boolean enabled;
    
}
