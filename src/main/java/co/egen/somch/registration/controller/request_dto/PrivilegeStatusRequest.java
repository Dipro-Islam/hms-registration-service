package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrivilegeStatusRequest {
	
	private String status;
	private String rejectReason;
	private String approveReason;
}
