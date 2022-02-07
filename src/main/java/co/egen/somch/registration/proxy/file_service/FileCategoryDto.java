package co.egen.somch.registration.proxy.file_service;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class FileCategoryDto {
	
	private String name;
	
	private List<FileDto> resourceBucketList;
	
}
