package com.egen.hsms.registration.repository;

import com.egen.hsms.registration.entity.PatientAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientAppointmentRepository
        extends JpaRepository<PatientAppointment, Long> {
}
