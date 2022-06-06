package co.egen.somch.registration.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrivilegeStatusRequest {
	
	private Boolean status;
	private String reason;
}
