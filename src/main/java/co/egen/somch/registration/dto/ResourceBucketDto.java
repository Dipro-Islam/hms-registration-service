package co.egen.somch.registration.dto;

import lombok.*;

import java.math.BigInteger;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketDto {
	
	private String id;
	private String fileRootLocation;
	private String fileRelativeLocation;
	private String fileNameWithoutExt;
	private String fileExt;
	private String fileStatus;
	private ResourceBucketCategoryDto resourceBucketCategory;
	private String resourceBucketCategoryName;
	
	
}
