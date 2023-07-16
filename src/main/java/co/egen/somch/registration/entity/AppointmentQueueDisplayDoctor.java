package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_appointment_queue_display_doctor")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayDoctor extends Auditable{
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "doctor_id")
	private String doctorId;

	@Column(name = "doctor_name")
	private String doctorName;

	@Column(name = "computer_ip")
	private String computerIp;  //doctor computer ip

	@Column(name = "room_number")
	private String roomNumber;  //

	@Column(name = "serial_number")
	private String serialNumber;  //

	@Column(name = "message")
	private String message;  //

}
