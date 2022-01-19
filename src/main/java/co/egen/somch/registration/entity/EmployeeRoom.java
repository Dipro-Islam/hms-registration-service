package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_employee_room")
@Getter
@Setter
@ToString
public class EmployeeRoom extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @Column(name = "employee_id", insertable = false, updatable = false)
    private String employeeId;
    
    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
    
    @Column(name = "room_id", insertable = false, updatable = false)
    private String roomId;
    
    @Column(name = "state")
    private Integer state;
}
