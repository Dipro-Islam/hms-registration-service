package com.egen.hsms.registration.dto.view;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class AppointedPatientView {
	
	private Long id;
	private String appointmentUid;
	private Date appointmentDate;
	private Integer appointmentStatus;
	
	private Long registrationId;
	private String registrationPatientUid;
	private String registrationPatientName;

}
