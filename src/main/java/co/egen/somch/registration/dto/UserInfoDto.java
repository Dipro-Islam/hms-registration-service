package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Accessors(chain = true)
public class UserInfoDto {
	
	private String id;
	private String keycloakUserId;
	private String name;
	private String username;
	private String password;
	private String mobileNumber;
	private String employeeId;
	
}
