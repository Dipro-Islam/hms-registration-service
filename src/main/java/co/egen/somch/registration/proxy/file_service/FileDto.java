package co.egen.somch.registration.proxy.file_service;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class FileDto {
	
	private String id;
	
	private String fileRootLocation;
	private String fileRelativeLocation;
	private String fileNameWithoutExt;
	private String fileExt;
	
	private String fileStatus;
	
	private FileCategoryDto resourceBucketCategory;
	private String resourceBucketCategoryName;
	
	
}
