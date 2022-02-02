package co.egen.somch.registration.entity;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "reg_department")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class Department extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "department_parent_id")
    private String departmentParentId;

    @Column(name = "name")
    @NotBlank
    private String name;
    
    @OneToMany(mappedBy = "department",fetch = FetchType.LAZY)
    private List<EmployeeDepartment> employeeDepartmentList;

    @OneToMany(mappedBy = "department",fetch = FetchType.LAZY)
    private List<DepartmentRoom> departmentRoomList;

    public Department(String id) {
        this.id = id;
    }
}
