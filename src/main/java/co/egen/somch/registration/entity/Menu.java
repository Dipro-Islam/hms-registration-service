package co.egen.somch.registration.entity;

import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

public class Menu {
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "icon")
	private String icon;
	
	@Column(name = "data")
	private String data;
	
	@Column(name = "parentId")
	private String parentId;
	
	
}
