package co.egen.somch.registration.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketCategoryDto {
	
	private String name;
	
	private List<ResourceBucketDto> resourceBucketList;
	
}
