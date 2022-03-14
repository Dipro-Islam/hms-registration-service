package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_lookup_detail")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class LookupDetail extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;
    
    @Column(name = "parent_id")
    private String parentId;

    @Column(name = "serial_no")
    private Integer serialNo;
    
    @Column(name = "lookup_detail_enum_key")
    private String lookupDetailEnumKey;
    
    @Column(name = "lookup_detail_enum_value")
    private String lookupDetailEnumValue;
    
    @Column(name = "lookup_detail_status_key")
    private String statusEnumKey;
    
    @Column(name = "lookup_detail_status_value")
    private String statusEnumValue;
    
}
