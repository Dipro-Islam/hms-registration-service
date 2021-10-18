package com.egen.hsms.common.entity;

import lombok.*;

import javax.persistence.*;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "rb_file_category")
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ResourceBucketCategory extends Auditable<String> {
	
	@Id
	@Column(name = "name")
	private String name;
	
	@OneToMany(mappedBy = "resourceBucketCategory",fetch = FetchType.LAZY)
	private List<ResourceBucket> resourceBucketList;
	
	
	public ResourceBucketCategory(String name) {
		this.name = name;
	}
}
