package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_employee_department")
//@Table(name = "reg_employee_department",
//  uniqueConstraints = {
//    @UniqueConstraint(name = "uk_reg_employee_department_employee_id_department_id",
//      columnNames = {"employee_id", "department_id"})
//  })
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeDepartment extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_department_employee_id"))
  private Employee employee;

  @Column(name = "employee_id", insertable = false, updatable = false)
  private String employeeId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "department_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_department_department_id"))
  private Department department;

  @Column(name = "department_id", insertable = false, updatable = false)
  private String departmentId;

}
