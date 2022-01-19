package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PersonSearchDto {
	
	private Integer serviceUnitId;
	private String jobTitle;
	private String jobType;
	private String employeeType;
}
