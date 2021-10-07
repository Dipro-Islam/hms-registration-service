package com.egen.hsms.registration.service;

import com.egen.hsms.common.entity.RoomView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomViewRepository;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.view.PatientAppointmentDto;
import com.egen.hsms.registration.dto.view.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.entity.PatientAppointment;
import com.egen.hsms.registration.entity.QPatientAppointment;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.PatientAppointmentRepository;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.egen.hsms.utill.common.DateUtility;
import com.egen.hsms.utill.common.DateUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.util.StringUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class PatientAppointmentService {

    private final EntityManager entityManager;
    private final RegistrationRepository registrationRepository;
    private final RegistrationService registrationService;
    private final PatientAppointmentRepository patientAppointmentRepository;
    private final RoomViewRepository roomViewRepository;


    @Autowired
    public PatientAppointmentService(EntityManager entityManager,
                                     RegistrationRepository registrationRepository,
                                     RegistrationService registrationService,
                                     PatientAppointmentRepository patientAppointmentRepository,
                                     RoomViewRepository roomViewRepository) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
        this.registrationService = registrationService;
        this.patientAppointmentRepository = patientAppointmentRepository;
        this.roomViewRepository = roomViewRepository;
    }

    public byte[] addPatientToQueue(PatientAddedQueueDto queueDto) throws JRException, IOException {

        synchronized (this) {
            String patientUid = queueDto.getPatientUid().trim();

            Registration registration = validateRegistration(patientUid);

            PatientAppointment patientAppointment = null;

            if (Objects.nonNull(registration)) {

                PatientAppointment appointment = new PatientAppointment();
                // TODO: need to develop prescription id generator
                appointment.setAppointmentUid(UUID.randomUUID().toString());
                appointment.setPatientId(registration.getId());
                appointment.setPatientUid(queueDto.getPatientUid());
                appointment.setServiceUnitId(queueDto.getServiceUnitId());
                appointment.setRoomId(queueDto.getRoomId());
                appointment.setAge(queueDto.getAge());
                appointment.setAppSerial(getAppointmentSerialNumber(queueDto));
                appointment.setStatus(1);
                appointment.setAppointStatus(1);

                patientAppointment = patientAppointmentRepository.save(appointment);
            }

            return generateOpdDepartmentSerialSlip(patientAppointment, registration);
        }

    }

    private Registration validateRegistration(String patientUid) {
        return registrationRepository
                .findByPatientUid(patientUid)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Registration not found with id [%s]", patientUid)));
    }

    private PatientAppointment validateAppointment(String appointmentId) {
        return patientAppointmentRepository
                .findByAppointmentUid(appointmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Appointment not found with id [%s]", appointmentId)));
    }

    public List<PatientQueueRoomStatusDto> getPatientQueueRoomStatus() {
        return patientAppointmentRepository.getPatientQueueRoomStatus();
    }

    public Page<RegistrationDto> getAllAppointedPatientList(int page, int size) {

        PageRequest pageRequest = PageRequest.of(page, size);

        List<RegistrationDto> registrationDtoList = patientAppointmentRepository.getAllAppointedPatientList(pageRequest).stream()
                .map(reg -> registrationService.getRegistrationDto(reg))
                .collect(Collectors.toList());

        return new PageImpl<>(registrationDtoList, pageRequest, patientAppointmentRepository.findAll().size());

    }

    public byte[] printOpdDepartmentSerialSlip(String appointmentUid) throws JRException, IOException {

        PatientAppointment appointment = validateAppointment(appointmentUid);
        Registration registration = validateRegistration(appointment.getPatientUid());

        return generateOpdDepartmentSerialSlip(appointment, registration);
    }


    public byte[] generateOpdDepartmentSerialSlip(PatientAppointment appointment,
                                                  Registration registration) throws JRException, IOException {

        String reportFilePath = ResourceUtils.getFile("classpath:opt/OpdDepartmentSerialSlip.jrxml")
                .getAbsolutePath();

        String logoPath = ResourceUtils.getFile("classpath:opt/blank-circle.png")
                .getAbsolutePath();

        Long roomId = appointment.getRoomId();
        RoomView room = roomViewRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id [%s]", roomId)));

        Map<String, Object> params = new HashMap<>();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        params.put("patientId", appointment.getAppointmentUid());
        params.put("serialNo", appointment.getAppSerial());
        params.put("patientName", registration.getPatientName());
        params.put("age", appointment.getAge());
        params.put("departmentName", room.getSuName());
        params.put("roomNo", room.getRoomName());
        params.put("appointmentDate", appointment.getAppointmentDate());

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public Page<PatientAppointmentDto> searchPatientAppointment(String startDate,
                                                                String endDate,
                                                                String patientUid,
                                                                Long serviceUnitId,
                                                                String consultation,
                                                                Integer page,
                                                                Integer size) {

        final QPatientAppointment appointment = QPatientAppointment.patientAppointment;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(startDate) && !StringUtils.isEmpty(endDate)) {
            whereCondition.or(appointment.appointmentDate.between(
                    DateUtility.getDateOrNullElse(startDate),
                    DateUtility.getDateOrNullElse(endDate)));
        }
        if (Objects.nonNull(patientUid)) {
            whereCondition.and(appointment.patientUid.like("%" + patientUid + "%"));
        }
        if (Objects.nonNull(serviceUnitId)) {
            whereCondition.and(appointment.serviceUnitId.eq(serviceUnitId));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<PatientAppointment> query = new JPAQuery<>(entityManager);
        query.from(appointment)
                .orderBy(appointment.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<Long> appointmentIdList = query.fetch().stream()
                .map(o -> o.getId())
                .collect(Collectors.toList());

        List<PatientAppointmentDto> appointmentDtoList = patientAppointmentRepository
                .getAppointedPatientList(appointmentIdList);

        return new PageImpl<>(appointmentDtoList, pageable, query.fetchCount());

    }


    public Page<PatientAppointmentDto> searchAppointedPatientList(String startDate,
                                                                  String endDate,
                                                                  String patientUid,
                                                                  Long serviceUnitId,
                                                                  String phoneNumber,
                                                                  Integer page,
                                                                  Integer size) {


        List<PatientAppointmentDto> appointmentDtoList = patientAppointmentRepository
                .getAppointedPatientListByStatus().stream()
                .filter(str ->
                        (str.getAppointmentDate().isAfter(startDate != null ? LocalDate.parse(startDate).minusDays(1) : LocalDate.MIN)
                                && str.getAppointmentDate().isBefore(endDate != null ? LocalDate.parse(endDate).plusDays(1) : LocalDate.MAX)) ||
                                str.getPatientUid().equals(patientUid) ||
                                str.getServiceUnitId().equals(serviceUnitId) ||
                                str.getPhoneNumber().equals(phoneNumber))
                .collect(Collectors.toList());

        System.out.println("size: " + appointmentDtoList.size());

        Pageable pageable = PageRequest.of(page, size);
        return new PageImpl<>(appointmentDtoList, pageable, appointmentDtoList.size());

    }


    public List<PatientAppointment> findAllByAppointmentDateAndServiceUnitIdAndRoomId(
            Date appointmentDate,
            Long serviceUnitId,
            Long roomId
    ) {

        LocalDateTime startDateTime = LocalDateTime.parse("2021-10-06T00:00:00");
        LocalDateTime endDateTime = LocalDateTime.parse("2021-10-06T23:59:59");

        String appointmentDate2 = DateUtils.formattedDate(new Date());
        System.out.println(appointmentDate2);

        Date startDate = DateUtility.convertToUtilDate(startDateTime);

        Date endDate = DateUtility.convertToUtilDate(endDateTime);


        return patientAppointmentRepository.getAllBetweenDateAndServiceUnitAndRoomId(startDate, endDate, 2L, 3L);
    }


    public Integer getAppointmentSerialNumber(PatientAddedQueueDto queueDto) {

        synchronized (this) {
            String appointmentDate = queueDto.getAppointmentDate();
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(appointmentDate), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(appointmentDate), LocalTime.parse("23:59:59")));
            Integer serialNo = patientAppointmentRepository
                    .getAllBetweenDateAndServiceUnitAndRoomId(startDate, endDate,
                            queueDto.getServiceUnitId(), queueDto.getRoomId()).size() + 1;
            return serialNo;
        }

    }
}
