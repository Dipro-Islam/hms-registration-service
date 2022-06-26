package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.DoctorRoomStatusEnum;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_doctor_room_log")
@Getter
@Setter
public class DoctorRoomLog extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    
    @Column(name = "doctorRoomStatusEnumKey")
	private String doctorRoomStatusEnumKey;
    
    /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @Column(name = "employee_id", insertable = false, updatable = false)
    private String employeeId;*/
    
    /*@ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
    
    @Column(name = "room_id", insertable = false, updatable = false)
    private String roomId;*/
    
    

}
