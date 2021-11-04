package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Getter
@Setter
@Table(name = "rb_file_category")
@ToString
@NoArgsConstructor
public class ResourceBucketCategory extends Auditable<String> {
	
	@Id
	@Column(name = "name")
	private String name;
	
	/*@JsonIgnore
	@OneToMany(mappedBy = "resourceBucketCategory",fetch = FetchType.LAZY)
	private List<ResourceBucket> resourceBucketList;*/
	
	
	public ResourceBucketCategory(String name) {
		this.name = name;
	}
}
