package co.egen.somch.registration.entity;

import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

public class Api {
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "uri")
	private String uri;
	
	@Column(name = "method")
	private String method;
	
	
}
