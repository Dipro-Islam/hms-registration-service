package com.egen.hsms.registration.dto;

import lombok.Data;

@Data
public class AppointedPatientSummary {
	
	private long patients;
	private String department;
	private String roomNumber;
	private  String doctor;
	private boolean status;
	
	public AppointedPatientSummary(long patients, String department, String roomNumber) {
		this.patients = patients;
		this.department = department;
		this.roomNumber = roomNumber;
	}

}
