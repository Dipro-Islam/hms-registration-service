package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayDoctorDto {

	private String id;

	private String doctorId;

	private String doctorName;

	private String computerIp;  //doctor computer ip

	private String roomNumber;  //

	private String serialNumber;  //

	private String message;  //

}
