package co.egen.somch.registration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AuthResponse {
	private String access_token;
	private Integer expires_in;
	private Integer refresh_expires_in;
	private String refresh_token;
	private String session_state;
	private String scope;

}
