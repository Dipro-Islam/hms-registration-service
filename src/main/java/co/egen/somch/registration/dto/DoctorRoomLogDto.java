package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigInteger;

@Getter
@Setter
@ToString
public class DoctorRoomLogDto {

	private String id;
	
	private String fullName;
	
	private Long userId;
	
	private Long departmentId;
	
	private String roomId;
	
	private Boolean enabled;
	
	
	
}
