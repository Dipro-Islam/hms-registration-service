package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class LookupDetailDto {
    
    private String id;
    
    @NotEmpty
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "parent_id")
    private String parentId;
    
    @Column(name = "serial_no")
    private Integer serialNo;
    
    private String lookupDetailEnumKey;
    private String lookupDetailEnumValue;
    
    private String statusEnumKey;
    private String statusEnumValue;
    
    private Boolean enabled;
}
