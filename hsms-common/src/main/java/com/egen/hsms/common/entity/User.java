package com.egen.hsms.common.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import org.hibernate.annotations.ColumnDefault;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Entity
@Table(name = "ssa_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class User extends Auditable<String>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="user_pk_no")
	private Long id;
	
	@Column(name = "user_uid")
    private String keycloakUserId;

	@Column(name = "user_name")
	private String username;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "designation")
	private String designation;

	@Column(name = "mobile")
	private String mobile;
	
	@Column(name = "user_role")
	private String userRole;

	@Email
	private String email;

	@Column(name = "user_role")
	@ColumnDefault("1")
	private Integer status;

}