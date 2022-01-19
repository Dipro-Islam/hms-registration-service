package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "reg_room")
@Getter
@Setter
@ToString
public class Room extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "room_uid")
    private String roomUid;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "room_description")
    private String roomDescription;

    @Column(name = "room_capacity")
    private Integer roomCapacity;

    @Column(name = "room_size")
    private String size;
    
    @Column(name = "floor_name")
    private String floorName;
    
    @Column(name = "status")
    private Integer status;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(name = "department_id", insertable = false, updatable = false)
    private String departmentId;

 
    
   /* @OneToMany(mappedBy = "room",fetch = FetchType.LAZY)
    private List<DoctorRoomLog> doctorRoomLogList;*/
    
    @OneToMany(mappedBy = "room",fetch = FetchType.LAZY)
    private List<EmployeeRoom> employeeRoomList;
    

}
