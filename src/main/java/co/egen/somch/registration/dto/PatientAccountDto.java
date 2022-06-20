package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.PatientRelationTypeEnum;
import co.egen.somch.registration.enums.PatientTypeEnum;
import co.egen.somch.registration.enums.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.Email;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class PatientAccountDto {
	private String id;
	@Email
	private String email;
	private String mobile;
	private String password;
	@Enumerated(EnumType.STRING)
	private RegistrationTypeEnum registrationTypeEnumKey;

	private String patientName;
	private String dob;
	private String genderId;
	private String genderName;
	@Enumerated(EnumType.STRING)
	private PatientTypeEnum patientTypeEnumKey;
	@Enumerated(EnumType.STRING)
	private PatientRelationTypeEnum patientRelationTypeEnumKey;
}
