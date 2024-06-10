package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reg_employee_roaster")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeRoaster extends Auditable {
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "department_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_roaster_department_id"))
  private Department department;

  @Column(name = "department_id", insertable = false, updatable = false)
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "ward_id")
  private String wardId;

  @Column(name = "ward_name")
  private String wardName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_roaster_employee_id"))
  private Employee employee;

  @Column(name = "employee_id", insertable = false, updatable = false)
  private String employeeId;

  @Column(name = "employee_nc_id")
  private String employeeNcId;

  @Column(name = "employee_name")
  private String employeeName;

  @Column(name = "designation")
  private String designation;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "hr_shift_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_roaster_hr_shift_id"))
  private HrShift hrShift;

  @Column(name = "hr_shift_id", insertable = false, updatable = false)
  private String hrShiftId;

  @Column(name = "hr_shift_enum_key")
  @Enumerated(EnumType.STRING)
  private HrShiftEnum hrShiftEnumKey;

  @Column(name = "hr_shift_enum_value")
  private String hrShiftEnumValue;

//  @Column(name = "hr_shift_name")
//  private String hrShiftName;

  @Column(name = "hr_shift_short_name")
  private String hrShiftShortName;

  @Column(name = "roaster_date")
  private LocalDate roasterDate;

  @Column(name = "from_date")
  private LocalDate fromDate;

  @Column(name = "to_date")
  private LocalDate toDate;

  @Column(name = "working_area_id")
  private String workingAreaId; // LookupDetail

  @Column(name = "working_area_name")
  private String workingAreaName; // LookupDetail

  @Column(name = "description_of_task_id")
  private String descriptionOfTaskId; // LookupDetail

  @Column(name = "description_of_task_name")
  private String descriptionOfTaskName; // LookupDetail

  public EmployeeRoaster(String id) {
    this.id = id;
  }
}
