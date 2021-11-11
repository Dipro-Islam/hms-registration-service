package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.core.io.Resource;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class FileInfoDto {
	
	private String fileRootPath;
	private String fileRelativePath;
	private String fileNameWithoutExt;
	private String fileExt;
	private String fileCategory;
	private Resource resource;
	
	public FileInfoDto(
		String fileRootPath, String fileRelativePath, String fileNameWithoutExt,
		String fileExt, String fileCategory, Resource resource) {
		this.fileRootPath = fileRootPath;
		this.fileRelativePath = fileRelativePath;
		this.fileNameWithoutExt = fileNameWithoutExt;
		this.fileExt = fileExt;
		this.fileCategory = fileCategory;
		this.resource = resource;
	}
}
