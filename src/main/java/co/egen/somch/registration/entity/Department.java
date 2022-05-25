package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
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
@AllArgsConstructor
@Accessors(chain = true)
public class Department extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "department_parent_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_department_department_parent_id"))
  private Department departmentParent;

  @Column(name = "department_parent_id" , insertable = false, updatable = false)
  private String departmentParentId;

  @Column(name = "report_header")
  private String reportHeader;

  @Column(name = "department_head")
  private String departmentHead;

  private Boolean clinical;
  private Boolean dental;
  private Boolean medical;
  private Boolean ipd;
  private Boolean pathology;
  private Boolean radiology;
  private Boolean defaultInd;
  private Boolean cashPoint;
  private Boolean eye;
  private Boolean dispensary;
  private Boolean centralStore;
  private Boolean prescriptionStore;
  private Boolean requisitionTo;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<EmployeeDepartment> employeeDepartmentList;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<DepartmentRoom> departmentRoomList;

  public Department(String id) {
    this.id = id;
  }
}
