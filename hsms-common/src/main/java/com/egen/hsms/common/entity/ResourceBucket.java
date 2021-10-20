package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.math.BigInteger;

@Entity
@Getter
@Setter
@Table(name = "rb_file")
@ToString
public class ResourceBucket extends Auditable<String> {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private BigInteger id;
	
	@Column(name = "file_root_location")
	private String fileRootLocation;
	
	@Column(name = "file_relative_location")
	private String fileRelativeLocation;
	
	@Column(name = "file_name_without_ext")
	private String fileNameWithoutExt;
	
	@Column(name = "file_ext")
	private String fileExt;
	
	@Column(name = "file_status")
	private String fileStatus;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "file_category", nullable = false)
	private ResourceBucketCategory resourceBucketCategory;
	
	@Column(name = "file_category", insertable = false, updatable = false)
	private String resourceBucketCategoryName;
	
}
