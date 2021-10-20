package com.egen.hsms.common.dto;

import lombok.Data;

@Data
public class DoctorRoom {
	
	private long patients;
	private String room;
	private String roomname;
	private String department;
	private String doctor;
	
	public DoctorRoom(String room, String roomname, String department, String doctor) {
		this.room = room;
		this.roomname = roomname;
		this.department = department;
		this.doctor = doctor;
	}

}
