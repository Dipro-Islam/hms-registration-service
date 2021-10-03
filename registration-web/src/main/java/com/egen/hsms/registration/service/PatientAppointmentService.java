package com.egen.hsms.registration.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.entity.PatientAppointment;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.PatientAppointmentRepository;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.egen.hsms.utill.common.DateUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PatientAppointmentService {

    private final RegistrationRepository registrationRepository;
    private final RegistrationService registrationService;
    private final PatientAppointmentRepository patientAppointmentRepository;


    @Autowired
    public PatientAppointmentService(RegistrationRepository registrationRepository,
                                     RegistrationService registrationService,
                                     PatientAppointmentRepository patientAppointmentRepository) {
        this.registrationRepository = registrationRepository;
        this.registrationService = registrationService;
        this.patientAppointmentRepository = patientAppointmentRepository;
    }

    public void addPatientToQueue(PatientAddedQueueDto queueDto) {

        String patientUid = queueDto.getPatientUid().trim();

        Optional<Registration> registrationOptional = registrationRepository
                .findByPatientUid(patientUid);

        if(!registrationOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Registration not found with id [%s]", patientUid));
        }

        registrationOptional.ifPresent(registration -> {
            registration.setDob(DateUtility.getDateByPattern(
                    queueDto.getDob(), "dd/MM/yyyy"));
            registrationRepository.save(registration);

            PatientAppointment appointment = new PatientAppointment();
            // TODO: need to develop prescription id generator
            appointment.setAppointmentUid(UUID.randomUUID().toString());
            appointment.setPatientId(registration.getId());
            appointment.setPatientUid(queueDto.getPatientUid());
            appointment.setServiceUnitId(queueDto.getServiceUnitId());
            appointment.setRoomId(queueDto.getRoomId());
            appointment.setAge(queueDto.getAge());
            appointment.setStatus(1);
            appointment.setAppointStatus(1);

            patientAppointmentRepository.save(appointment);
        });


    }

    public List<PatientQueueRoomStatusDto> getPatientQueueRoomStatus() {
        return patientAppointmentRepository.getPatientQueueRoomStatus();
    }

    public Page<RegistrationDto> getAllAppointedPatientList(int page, int size) {

        PageRequest pageRequest = PageRequest.of(page,size);

        List<RegistrationDto> registrationDtoList = patientAppointmentRepository.getAllAppointedPatientList(pageRequest).stream()
                .map(reg-> registrationService.getRegistrationDto(reg))
                .collect(Collectors.toList());

        return new PageImpl<>(registrationDtoList, pageRequest, patientAppointmentRepository.findAll().size()) ;

    }
}
