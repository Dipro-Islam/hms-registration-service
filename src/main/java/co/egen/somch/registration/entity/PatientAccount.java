package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Email;
import java.util.List;

@Entity
@Table(name = "reg_patient_account")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientAccount extends Auditable {
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Email
	@Column(name = "email")
	private String email;

	@Column(name = "mobile")
	private String mobile;
	
	@Column(name = "password")
	private String password;
	
	@OneToMany(mappedBy = "patientAccount",fetch = FetchType.LAZY)
	private List<PatientRegInfo> patientRegInfoList;
	
	

}
