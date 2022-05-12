package co.egen.somch.registration.dto;

import co.egen.somch.registration.entity.PatientRegInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientRegDocDto {
	
	private String id;
	
	private String name;
	
	private String fileId;
	
	private PatientRegInfo patientRegInfo;
	
	private String patientRegInfoId;
	
	
}
