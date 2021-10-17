package com.egen.hsms.common.dto;

import com.egen.hsms.common.entity.ResourceBucket;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketCategoryDto {
	
	private String name;
	
	private List<ResourceBucket> resourceBucketList;
	
}
