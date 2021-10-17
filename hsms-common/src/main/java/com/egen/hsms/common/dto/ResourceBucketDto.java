package com.egen.hsms.common.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketDto {
	
	private Integer id;
	private String fileRootLocation;
	private String fileRelativeLocation;
	private String fileNameWithoutExt;
	private String fileExt;
	private String fileStatus;
	private Long employeeId;
	private Long patientId;
	private ResourceBucketCategoryDto resourceBucketCategory;
	private String resourceBucketCategoryName;
	
	
}
