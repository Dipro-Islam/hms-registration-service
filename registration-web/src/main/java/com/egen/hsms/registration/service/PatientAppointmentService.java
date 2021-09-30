package com.egen.hsms.registration.service;

import com.egen.hsms.registration.repository.PatientAppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientAppointmentService {

    private final PatientAppointmentRepository patientAppointmentRepository;

    @Autowired
    public PatientAppointmentService(PatientAppointmentRepository patientAppointmentRepository) {
        this.patientAppointmentRepository = patientAppointmentRepository;
    }
}
