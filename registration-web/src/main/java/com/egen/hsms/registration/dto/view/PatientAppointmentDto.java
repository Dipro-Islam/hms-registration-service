package com.egen.hsms.registration.dto.view;


import java.time.LocalDate;

public interface PatientAppointmentDto {

    String getAppointmentId();

    String getAppointmentUid();

    LocalDate getAppointmentDate();

    Long getPatientId();

    String getPatientUid();

    String getPatientName();

    String getAge();

    String getGender();

    String getPhoneNumber();

    Long getServiceUnitId();

    String getServiceUnitName();


}
