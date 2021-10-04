package com.egen.hsms.registration.service;

import com.egen.hsms.common.entity.RoomView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomViewRepository;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.entity.PatientAppointment;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.PatientAppointmentRepository;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.egen.hsms.utill.common.DateUtility;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PatientAppointmentService {

    private final RegistrationRepository registrationRepository;
    private final RegistrationService registrationService;
    private final PatientAppointmentRepository patientAppointmentRepository;
    private final RoomViewRepository roomViewRepository;


    @Autowired
    public PatientAppointmentService(RegistrationRepository registrationRepository,
                                     RegistrationService registrationService,
                                     PatientAppointmentRepository patientAppointmentRepository,
                                     RoomViewRepository roomViewRepository) {
        this.registrationRepository = registrationRepository;
        this.registrationService = registrationService;
        this.patientAppointmentRepository = patientAppointmentRepository;
        this.roomViewRepository = roomViewRepository;
    }

    public byte[] addPatientToQueue(PatientAddedQueueDto queueDto) throws JRException, IOException {

        String patientUid = queueDto.getPatientUid().trim();

        Registration registration = validateRegistration(patientUid);

        PatientAppointment patientAppointment = null;

        if(Objects.nonNull(registration)) {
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

            patientAppointment = patientAppointmentRepository.save(appointment);
        }

        return generateOpdDepartmentSerialSlip(patientAppointment, registration);

    }

    private Registration validateRegistration(String patientUid) {
        return registrationRepository
                .findByPatientUid(patientUid)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Registration not found with id [%s]", patientUid)));
    }

    private PatientAppointment validateAppointment(String appointmentId) {
        return patientAppointmentRepository
                .findByAppointmentUid(appointmentId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Appointment not found with id [%s]", appointmentId)));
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

    public byte[] printOpdDepartmentSerialSlip(String appointmentUid) throws JRException, IOException {

        PatientAppointment appointment = validateAppointment(appointmentUid);
        Registration registration = validateRegistration(appointment.getPatientUid());
        
        return generateOpdDepartmentSerialSlip(appointment, registration);
    }


    public byte[] generateOpdDepartmentSerialSlip(PatientAppointment appointment,
                                                  Registration registration) throws JRException, IOException {

        String reportFilePath =  ResourceUtils.getFile("classpath:opt/OpdDepartmentSerialSlip.jrxml")
                .getAbsolutePath();

        String logoPath =  ResourceUtils.getFile("classpath:opt/blank-circle.png")
                .getAbsolutePath();

        Long roomId = appointment.getRoomId();
        RoomView room = roomViewRepository.findById(roomId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Room not found with id [%s]", roomId)));

        Map<String, Object> params = new HashMap<>();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        params.put("patientId", appointment.getAppointmentUid());
        params.put("serialNo", "15");
        params.put("patientName", registration.getPatientName());
        params.put("age", appointment.getAge());
        params.put("departmentName", room.getSuName());
        params.put("roomNo", room.getRoomName());
        params.put("appointmentDate", appointment.getAppointmentDate());

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
