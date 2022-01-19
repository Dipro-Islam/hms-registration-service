package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_lookup_detail")
@Getter
@Setter
@ToString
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
    private Long parentId;

    @Column(name = "serial_no")
    private Integer serialNo;

    private Integer status;
}
