package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.RegistrationTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.Email;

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

}
