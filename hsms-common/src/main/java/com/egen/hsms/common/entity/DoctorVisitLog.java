package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;

import com.egen.hsms.common.dto.DoctorRoomStatus;

@Entity
@Table(name = "doctor_room_in_log")
@Getter
@Setter
public class DoctorVisitLog extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "doctor_room_in_log_pk_no")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_pk_no")
    private User user;

    @ManyToOne
    @JoinColumn(name = "room_pk_no")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "su_pk_no")
    private Department department;

    @Column(name = "doctor_person_pk_no")
    private Long employee;
    
    @Column(name = "state")
	private Integer state;
    
    @Column(name = "full_name")
	private String fullName;
	
	public DoctorRoomStatus getState () {
        return DoctorRoomStatus.parse(this.state);
    }

    public void setState(DoctorRoomStatus state) {
        this.state = state.getValue();
    }

}
