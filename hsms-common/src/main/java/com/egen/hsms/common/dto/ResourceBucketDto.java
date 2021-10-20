package com.egen.hsms.common.dto;

import lombok.*;

import java.math.BigInteger;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketDto {
	
	private BigInteger id;
	private String fileRootLocation;
	private String fileRelativeLocation;
	private String fileNameWithoutExt;
	private String fileExt;
	private String fileStatus;
	private ResourceBucketCategoryDto resourceBucketCategory;
	private String resourceBucketCategoryName;
	
	
}
