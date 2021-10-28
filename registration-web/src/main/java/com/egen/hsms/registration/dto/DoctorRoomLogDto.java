package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigInteger;

@Getter
@Setter
@ToString
public class DoctorRoomLogDto {

	private BigInteger id;
	
	private String fullName;
	
	private BigInteger userId;
	
	private BigInteger departmentId;
	
	private BigInteger roomId;
	
	
	private Integer state;
	
}
