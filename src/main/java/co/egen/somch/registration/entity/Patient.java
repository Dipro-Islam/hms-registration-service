package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Email;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reg_patient")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Patient extends Auditable {
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Email
	private String email;

	@Column(name = "mobile")
	private String mobile;
	
	@Column(name = "name")
	private String name;
	
	@OneToMany(mappedBy = "patient",fetch = FetchType.LAZY)
	private List<PatientRegInfo> patientRegInfoList;
	
	

}
