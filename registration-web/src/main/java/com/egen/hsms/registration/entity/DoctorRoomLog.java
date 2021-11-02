package com.egen.hsms.registration.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import javax.persistence.*;
import java.math.BigInteger;

@Entity
@Getter
@Setter
@Table(name = "doctor_room_in_log")
@ToString
public class DoctorRoomLog extends Auditable<String> {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "doctor_room_in_log_pk_no")
	private Long id;
	
	@Column(name = "full_name")
	private String fullName;
	
	@Column(name = "user_pk_no")
	private Long userId;
	
	@Column(name = "su_pk_no")
	private Long departmentId;
	
	@Column(name = "room_pk_no")
	private Long roomId;
	
	@Column(name = "doctor_person_pk_no")
	private BigInteger emplyee;
	
	@Column(name = "state")
	private Integer state;
	
	public DoctorRoomStatus getState () {
        return DoctorRoomStatus.parse(this.state);
    }

    public void setState(DoctorRoomStatus state) {
        this.state = state.getValue();
    }
	
}
