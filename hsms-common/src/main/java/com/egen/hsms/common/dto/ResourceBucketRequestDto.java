package com.egen.hsms.common.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketRequestDto {
	
	private Long employeeId;
	private Long patientId;
	private String categoryName;
}
