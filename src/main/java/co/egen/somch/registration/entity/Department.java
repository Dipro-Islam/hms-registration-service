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

  @Column(name = "name",nullable = false, unique = true)
  private String name;

  @Column(name = "report_header")
  private String reportHeader;

  @Column(name = "department_head")
  private String departmentHead;

  @Column(name = "opd")
  private Boolean opd;
  
  @Column(name = "ipd")
  private Boolean ipd;

  @Column(name = "dental")
  private Boolean dental;

  @Column(name = "eye")
  private Boolean eye;

  @Column(name = "emergency")
  private Boolean emergency;

  @Column(name = "therapy")
  private Boolean therapy;

  @Column(name = "radiology")
  private Boolean radiology;

  @Column(name = "pathology")
  private Boolean pathology;

  @Column(name = "laboratory")
  private Boolean laboratory;

  @Column(name = "blood_bank")
  private Boolean bloodBank;

  @Column(name = "ot")
  private Boolean ot;

  @Column(name = "icu")
  private Boolean icu;

  @Column(name = "gynecology")
  private Boolean gynecology;

  @Column(name = "telemedicine")
  private Boolean telemedicine;

  @Column(name = "other")
  private Boolean other;

  @Column(name = "default_flag")
  private Boolean defaultFlag;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<DepartmentRoom> departmentRoomList;

  @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
  private List<EmployeeRoaster> employeeRoasterList;

  public Department(String id) {
    this.id = id;
  }
}
