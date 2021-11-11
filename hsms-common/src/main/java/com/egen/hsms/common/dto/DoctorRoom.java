package com.egen.hsms.common.dto;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DoctorRoom {
	
	private long id;
	private long departmentId;
	private long patients;
	private String room;
	private String roomname;
	private String department;
	private String doctor;
	private Integer state;
	private Set<String> doctors = new HashSet<>(); 
	
	public DoctorRoom(long id,long departmentId,String room, String roomname, String department, String doctor,Integer state) {
		this.id = id;
		this.departmentId = departmentId;
		this.room = room;
		this.roomname = roomname;
		this.department = department;
		this.doctor = doctor;
		this.state = state;
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DoctorRoom that = (DoctorRoom) o;
        return Objects.equals(this.getRoom(),that.getRoom());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getRoom());
    }

}
