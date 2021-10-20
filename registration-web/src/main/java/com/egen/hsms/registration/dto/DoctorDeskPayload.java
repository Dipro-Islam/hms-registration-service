package com.egen.hsms.registration.dto;

import java.util.List;

import com.egen.hsms.common.dto.DoctorRoom;

import lombok.Data;

@Data
public class DoctorDeskPayload {
	
	private long patients;
	private int rooms;
	private String department;
	private List<DoctorRoom> doctorrooms;

}
