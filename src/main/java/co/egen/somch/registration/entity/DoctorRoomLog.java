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


    @Column(name = "doctor_room_status_enum_key")
    private String doctorRoomStatusEnumKey;



}
