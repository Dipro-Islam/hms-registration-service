package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_employee_room", uniqueConstraints = {
  @UniqueConstraint(name = "uk_reg_employee_room_employee_id_room_id", columnNames = {"employee_id", "room_id"})
})
@Getter
@Setter
@Accessors(chain = true)
public class EmployeeRoom extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_room_employee_id"))
    private Employee employee;
    
    @Column(name = "employee_id", insertable = false, updatable = false)
    private String employeeId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_employee_room_room_id"))
    private Room room;
    
    @Column(name = "room_id", insertable = false, updatable = false)
    private String roomId;
}
