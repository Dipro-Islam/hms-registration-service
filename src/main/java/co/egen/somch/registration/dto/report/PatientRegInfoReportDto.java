package co.egen.somch.registration.dto.report;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PatientRegInfoReportDto {
	private String patientName;
	private String patientRegId;
	private String bloodGroupName;
	private String genderName;
	private String dob;
}
