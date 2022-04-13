package co.egen.somch.registration.dto;

import co.egen.somch.registration.entity.DepartmentRoom;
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
    private String reportHeader;
    private String departmentHead;

    private Boolean clinical;
    private Boolean dental;
    private Boolean medical;
    private Boolean pathology;
    private Boolean radiology;
    private Boolean defaultInd;
    private Boolean eye;
    private Boolean dispensary;
    private Boolean ipd;

    @NotEmpty
    private String name;
    private Boolean enabled;
    
    
    
    private List<DepartmentRoomDto> departmentRoomList;
}
