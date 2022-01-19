package co.egen.somch.registration.dto;

import co.egen.somch.registration.dto.projection.DoctorRoomProjection;
import lombok.Data;

import java.util.Set;

@Data
public class DoctorDeskPayload {
	
	private long patients;
	private int rooms;
	private String department;
	private Set<DoctorRoomProjection> doctorrooms;

}
