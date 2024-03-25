package co.egen.somch.registration.entity;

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

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_roaster_employee_id"))
  private Employee employee;

  @Column(name = "employee_id", insertable = false, updatable = false)
  private String employeeId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "shift_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_roaster_shift_id"))
  private Shift shift;

  @Column(name = "shift_id", insertable = false, updatable = false)
  private String shiftId;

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
}
