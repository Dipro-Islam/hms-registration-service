package co.egen.somch.registration.dto;

import co.egen.somch.registration.entity.EmployeeDepartment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class DepartmentDto {
    
    private String id;
    private String departmentParentId;
    
    @NotEmpty
    private String name;
    
    private Boolean enabled;
    
    private List<EmployeeDepartment> employeeDepartmentList;
    
    @Override
    public String toString() {
        return "DepartmentDto{" + "id='" + id + '\'' + ", departmentParentId='" + departmentParentId + '\''
            + ", name='" + name + '\'' + ", enabled=" + enabled + '}';
    }
}
