package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.OSTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.Email;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reg_patient_account")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientAccount extends Auditable {
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Email
	@Column(name = "email")
	private String email;

	@Column(name = "mobile" ,unique = true)
	private String mobile;
	
	@Column(name = "password")
	private String password;

	@Column(name = "otp")
	private String otp;  //create account otp

	@Column(name = "otp_expire_time")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime otpExpireTime; //create account otp

	@Column(name = "otp_verified")
	private Boolean otpVerified; //create account otp

	@Column(name = "forget_password_otp")
	private String forgetPasswordOtp;

	@Column(name = "forget_password_otp_expire_time")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime forgetPasswordOtpExpireTime;

	@Column(name = "forget_password_otp_verified")
	private Boolean forgetPasswordOtpVerified;

	@Column(name = "os_type")
	private OSTypeEnum osType;

	@Column(name = "registration_type_enum_key", nullable = false)
	@Enumerated(EnumType.STRING)
	private RegistrationTypeEnum registrationTypeEnumKey;

	@OneToMany(mappedBy = "patientAccount",fetch = FetchType.LAZY)
	private List<PatientRegInfo> patientRegInfoList;

	public PatientAccount(String id) {
		this.id = id;
	}

}
