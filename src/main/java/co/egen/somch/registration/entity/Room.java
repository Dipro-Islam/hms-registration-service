package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "reg_room", uniqueConstraints = {
    @UniqueConstraint(name = "uk_reg_room_name", columnNames = "name")
})
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Room extends Auditable {
  
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;
  
  @Column(name = "name")
  private String name;
  
  @Column(name = "description")
  private String description;
  
  @Column(name = "capacity")
  private Integer capacity;
  
  @Column(name = "size")
  private String size;
  
  @Column(name = "floor_id")
  private String floorId; //lookup detail
  
  @Column(name = "floor_name")
  private String floorName; //lookup detail
  
  @Column(name = "building_id")
  private String buildingId; //lookup detail
  
  @Column(name = "building_name")
  private String buildingName;//lookup detail
    
   /* @OneToMany(mappedBy = "room",fetch = FetchType.LAZY)
    private List<DoctorRoomLog> doctorRoomLogList;*/
  
  @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
  private List<EmployeeRoom> employeeRoomList;
  
  @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
  private List<DepartmentRoom> departmentRoomList;
  
  @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
  private List<AppointmentQueueDisplayRoom> appointmentQueueDisplayRoomList;
  
  public Room(String id) {
    this.id = id;
  }
}
