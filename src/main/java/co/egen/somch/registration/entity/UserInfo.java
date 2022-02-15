package co.egen.somch.registration.entity;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_user_info", uniqueConstraints={
	@UniqueConstraint( name = "uk_reg_user_info_username",  columnNames ="username")
})
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class UserInfo extends Auditable {
	
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "keycloakUserId")
	private String keycloakUserId;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "username")
	private String username;
	
	@Column(name = "password")
	private String password;
	
	
	@Column(name = "mobile_number")
	private String mobileNumber;
	
	@Column(name = "employee_id")
	private String employeeId;
	
}
