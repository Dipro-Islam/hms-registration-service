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
	@Column(name = "doctor_person_pk_no")
	private BigInteger id;
	
	@Column(name = "full_name")
	private String fullName;
	
	@Column(name = "user_pk_no")
	private BigInteger userId;
	
	@Column(name = "su_pk_no")
	private BigInteger departmentId;
	
	@Column(name = "room_pk_no")
	private BigInteger roomId;
	
	@Column(name = "state")
	private Integer state;
	
}
