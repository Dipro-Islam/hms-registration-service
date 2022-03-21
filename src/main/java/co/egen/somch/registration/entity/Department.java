package co.egen.somch.registration.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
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
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "department_parent_id")
  private String departmentParentId;

  @Column(name = "report_header")
  private String reportHeader;

  @Column(name = "department_head")
  private String departmentHead;

  @NotBlank
  @Column(name = "name")
  private String name;
  
  private Boolean clinical;
  private Boolean dental;
  private Boolean medical;
  private Boolean pathology;
  private Boolean radiology;
  private Boolean defaultInd;
  private Boolean eye;
  private Boolean dispensary;
  private Boolean ipd;
  
  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<EmployeeDepartment> employeeDepartmentList;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<DepartmentRoom> departmentRoomList;

  public Department(String id) {
    this.id = id;
  }
}
