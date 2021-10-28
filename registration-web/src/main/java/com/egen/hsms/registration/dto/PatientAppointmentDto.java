package com.egen.hsms.registration.dto;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.registration.entity.Registration;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class PatientAppointmentDto {
	
	private Long id;
	
	private String appointmentUid;
	
	private Date appointmentDate = new Date();
	
	private Long doctorPersonId;
	
	private Registration registration;
	
	private Long patientId;
	
	private String patientUid;
	
	private Department department;
	
	private Room room;
	
	private Long roomId;
	
	private Long priorityLookupId;
	
	private String priorityLookupDescription;
	
	private String roomLookupDescription;
	
	private Integer ageYear;
	
	private String appointType;
	
	private Integer appointStatus;
	
}
