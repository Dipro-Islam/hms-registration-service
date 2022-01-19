package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_employee_department")
@Getter
@Setter
@ToString
public class EmployeeDepartment extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    @Column(name = "status")
    private Integer status;
    
    @ManyToOne()
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @Column(name = "employee_id", insertable = false, updatable = false)
    private String employeeId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
    
    @Column(name = "department_id", insertable = false, updatable = false)
    private String departmentId;
    
    
}
