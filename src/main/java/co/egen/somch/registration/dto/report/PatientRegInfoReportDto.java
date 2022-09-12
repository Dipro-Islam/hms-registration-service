package co.egen.somch.registration.dto.report;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientRegInfoReportDto {
	private String patientName;
	private String patientRegId;
	private String bloodGroupName;
	private String genderName;
	private String dob;
}
