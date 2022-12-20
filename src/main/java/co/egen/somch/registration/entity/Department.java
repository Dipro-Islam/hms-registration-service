package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "reg_department")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Department extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "report_header")
  private String reportHeader;

  @Column(name = "department_head")
  private String departmentHead;

  private Boolean opd;
  private Boolean ipd;
  private Boolean dental;
  private Boolean eye;
  private Boolean emergency;
  private Boolean therapy;

  private Boolean radiology;
  private Boolean pathology;
  private Boolean laboratory;
  private Boolean bloodBank;

  private Boolean defaultFlag;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<DepartmentRoom> departmentRoomList;

  public Department(String id) {
    this.id = id;
  }
}
