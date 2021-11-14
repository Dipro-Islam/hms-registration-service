package com.egen.hsms.registration.service;

import com.egen.hsms.common.dto.DoctorRoom;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.QDoctorVisitLog;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.utill.DateUtility;
import com.egen.hsms.registration.dto.AppointedPatientSummary;
import com.egen.hsms.registration.dto.AppointmentStatus;
import com.egen.hsms.registration.dto.DoctorDeskPayload;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.PatientAppointmentSearchDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.dto.view.AppointedPatientView;
import com.egen.hsms.registration.dto.view.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.entity.*;
import com.egen.hsms.registration.exception.AppointmentFoundException;
import com.egen.hsms.registration.exception.RegistrationNotCompleteException;
import com.egen.hsms.registration.repository.PatientAppointmentRepository;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.egen.hsms.security.model.CurrentUser;
import com.egen.hsms.security.model.CurrentUserProvider;
import com.egen.hsms.common.utill.ListUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.apache.commons.lang.StringUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.egen.hsms.registration.dto.AppointmentStatus.*;

@Service
@Slf4j
public class PatientAppointmentService {
    
    private final EntityManager entityManager;
    private final RegistrationRepository registrationRepository;
    private final RegistrationService registrationService;
    private final PatientAppointmentRepository patientAppointmentRepository;
    private final RoomRepository roomRepository;
    private final CurrentUserProvider currentUserProvider;
    private final DepartmentRepository departmentRepository;
    private final IdGeneratorService idGeneratorService;

    
    @Autowired
    public PatientAppointmentService(EntityManager entityManager,
                                     CurrentUserProvider currentUserProvider,
                                     RegistrationRepository registrationRepository,
                                     RegistrationService registrationService,
                                     PatientAppointmentRepository patientAppointmentRepository,
                                     RoomRepository roomRepository,
                                     DepartmentRepository departmentRepository,
                                     IdGeneratorService idGeneratorService) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
        this.registrationService = registrationService;
        this.patientAppointmentRepository = patientAppointmentRepository;
        this.roomRepository = roomRepository;
        this.currentUserProvider = currentUserProvider;
        this.departmentRepository = departmentRepository;
        this.idGeneratorService = idGeneratorService;
    }
    
    public String addPatientToQueue(PatientAddedQueueDto queueDto) throws JRException, IOException {

        String patientUid = queueDto.getPatientUid().trim();

//        if(!isDoctorAvailable(queueDto)) {
//            throw new DoctorNotAvailableException(String
//                    .format("Doctor not available registration id [%s] !!!!", queueDto.getPatientUid()));
//        }

        //TODO check already appointed or not (DONE)
        if(isPatientAlreadyInQueue(queueDto)) {
            throw new AppointmentFoundException(String
                    .format("Patient already in queue registration id [%s] !!!!", queueDto.getPatientUid()));
        }

        Registration registration = validateRegistration(patientUid);

        if(Objects.isNull(registration.getServiceId())) {
            throw new RegistrationNotCompleteException(String
                    .format("Registration not complete with id [%s] !!!!", queueDto.getPatientUid()));
        }

        PatientAppointment appointment = null;
        
        if (Objects.nonNull(registration)) {
            synchronized (this) {
                appointment = new PatientAppointment();
                // TODO: need to develop prescription id generator (DONE)           
                appointment.setRegistration(registration);
                appointment.setPatientUid(queueDto.getPatientUid());
                appointment.setDepartment(validateDepartment(queueDto));
                appointment.setRoom(validateRoom(queueDto));
                appointment.setAge(queueDto.getAge());
                appointment.setAppSerial(getAppointmentSerialNumber(queueDto));
                appointment.setStatus(1);
                appointment.setAppointStatus(PENDING);
                appointment = patientAppointmentRepository.save(appointment);
                appointment.setAppointmentUid(idGeneratorService.getAppointmentId(appointment.getId()));
                appointment = patientAppointmentRepository.save(appointment);
            }
        }
        
        return appointment.getAppointmentUid();
        
    }
    
    private Registration validateRegistration(String patientUid) {
        return registrationRepository.findByPatientUid(patientUid)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Registration not found with id [%s]", patientUid)));
    }
    
    private PatientAppointment validateAppointment(String appointmentId) {
        return patientAppointmentRepository.findByAppointmentUid(appointmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Appointment not found with id [%s]", appointmentId)));
    }

    public Department validateDepartment(PatientAddedQueueDto queueDto) {
        Long departmentId = queueDto.getDepartmentId();
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }

    public Room validateRoom(PatientAddedQueueDto queueDto) {
        Long id = queueDto.getRoomId();
        return roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id [%s]", id)));
    }

    public List<PatientQueueRoomStatusDto> getPatientQueueRoomStatus() {
        return patientAppointmentRepository.getPatientQueueRoomStatus();
    }
    
    public Page<RegistrationDto> getAllAppointedPatientList(int page, int size) {
        
        return patientAppointmentRepository.getAllAppointedPatientList(PageRequest.of(page, size))
            .map(reg -> registrationService.getRegistrationDto(reg));
        
    }
    
    public byte[] printOpdDepartmentSerialSlip(String appointmentUid) throws JRException, IOException {
        
        PatientAppointment appointment = validateAppointment(appointmentUid);
        Registration registration = validateRegistration(appointment.getPatientUid());
        
        return generateOpdDepartmentSerialSlip(appointment, registration);
    }
    
    
    public byte[] generateOpdDepartmentSerialSlip(PatientAppointment appointment,
                                                  Registration registration) throws JRException, IOException {
        
        String reportFilePath = ResourceUtils.getFile("classpath:opd/OpdDepartmentSerialSlip.jrxml")
            .getAbsolutePath();
        
        String logoPath = ResourceUtils.getFile("classpath:opd/blank-circle.png")
            .getAbsolutePath();

        Map<String, Object> params = new HashMap<>();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        params.put("patientId", registration.getPatientUid());
        params.put("serialNo", appointment.getAppSerial());
        params.put("patientName", registration.getPatientName());
        params.put("age", appointment.getAge());
        params.put("departmentName", appointment.getDepartment().getDepartmentName());
        params.put("roomNo", appointment.getRoom().getRoomName());
        params.put("appointmentDate", appointment.getAppointmentDate());
        
        JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);
        
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
    
    public Page<PatientAppointment> searchPatientAppointment(PatientAppointmentSearchDto searchDto) {
        
        final QPatientAppointment appointment = QPatientAppointment.patientAppointment;
        BooleanBuilder whereCondition = new BooleanBuilder();
        whereCondition.and(appointment.appointStatus.eq(AppointmentStatus.PENDING.getValue()));
        if (!StringUtils.isEmpty(searchDto.getStartDate())
            && !StringUtils.isEmpty(searchDto.getEndDate())) {
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                                                               .of(LocalDate.parse(searchDto.getStartDate()), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                                                             .of(LocalDate.parse(searchDto.getEndDate()), LocalTime.parse("23:59:59")));
            whereCondition.or(appointment.appointmentDate.between(startDate, endDate));
        }
        if (!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
            whereCondition.and(appointment.registration.patientUid.eq(searchDto.getRegistrationNo()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            whereCondition.and(appointment.department.id.eq(searchDto.getDepartmentId()));
        }
        
        if (!StringUtils.isEmpty((searchDto.getSearchTerm()))) {
            BooleanBuilder termCondition = new BooleanBuilder();
            termCondition.or(appointment.registration.patientUid.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.registration.patientName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.registration.phoneNumber.containsIgnoreCase(searchDto.getSearchTerm()));
            if (Objects.nonNull(searchDto.getDepartmentId())) {
                termCondition.or(appointment.department.departmentName.containsIgnoreCase(searchDto.getSearchTerm()));
            }
            
            whereCondition.and(termCondition);
        }
        
        //TODO where is consultation
        
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        final JPAQuery<PatientAppointment> query = new JPAQuery<>(entityManager);
        query.from(appointment)
            .orderBy(appointment.id.desc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
        
    }
    
    
    public Page<PatientAppointment> searchAppointedPatientList(PatientAppointmentSearchDto searchDto) {
        
        
        final QPatientAppointment appointment = QPatientAppointment.patientAppointment;
        BooleanBuilder whereCondition = new BooleanBuilder();
        whereCondition.and(appointment.appointStatus.eq(AppointmentStatus.PATIENT_ROOM_OUT.getValue()));
        if (!StringUtils.isEmpty(searchDto.getStartDate())
            && !StringUtils.isEmpty(searchDto.getEndDate())) {
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                                                               .of(LocalDate.parse(searchDto.getStartDate()), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                                                             .of(LocalDate.parse(searchDto.getEndDate()), LocalTime.parse("23:59:59")));
            whereCondition.or(appointment.appointmentDate.between(startDate, endDate));
        }
        
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            whereCondition.and(appointment.department.id.eq(searchDto.getDepartmentId()));
        }
        if (!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
            whereCondition.and(appointment.registration.patientUid.eq(searchDto.getRegistrationNo()));
        }
        if (!StringUtils.isEmpty(searchDto.getMobile())) {
            whereCondition.and(appointment.registration.phoneNumber.eq(searchDto.getMobile()));
        }
        //TODO this is not need search term
        if (!StringUtils.isEmpty((searchDto.getSearchTerm()))) {
            BooleanBuilder termCondition = new BooleanBuilder();
            termCondition.or(appointment.registration.patientUid.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.registration.patientName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.registration.phoneNumber.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.department.departmentName.containsIgnoreCase(searchDto.getSearchTerm()));
            whereCondition.and(termCondition);
        }
        
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        final JPAQuery<PatientAppointment> query = new JPAQuery<>(entityManager);
        query.from(appointment)
            .orderBy(appointment.id.desc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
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
                                                          queueDto.getDepartmentId(), queueDto.getRoomId()).size() + 1;
            return serialNo;
        }
        
    }
    
    public Page<PatientAppointmentView> searchPatientAppointmentList(PatientAppointmentSearchDto searchDto) {
        final QPatientAppointmentView appointment = QPatientAppointmentView.patientAppointmentView;
        BooleanBuilder whereCondition = new BooleanBuilder();
        whereCondition.and(appointment.departmentId.isNotNull());
        
        if (!StringUtils.isEmpty(searchDto.getStartDate())
            && !StringUtils.isEmpty(searchDto.getEndDate())) {
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                                                               .of(LocalDate.parse(searchDto.getStartDate()), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                                                             .of(LocalDate.parse(searchDto.getEndDate()), LocalTime.parse("23:59:59")));
            whereCondition.and(appointment.patientAppointmentDate.between(startDate, endDate));
        }
        
        if (Objects.nonNull(searchDto.getRegistrationNo())) {
            whereCondition.and(appointment.registrationNo.eq(searchDto.getRegistrationNo()));
        }
        if (Objects.nonNull(searchDto.getMobile())) {
            whereCondition.and(appointment.mobile.eq(searchDto.getMobile()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            whereCondition.and(appointment.departmentId.eq(searchDto.getDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getDepartmentName())) {
            whereCondition.and(appointment.departmentName.eq(searchDto.getDepartmentName()));
        }
        if (Objects.nonNull(searchDto.getStatus()) &&
            (searchDto.getStatus() == PENDING.getValue()
                || searchDto.getStatus() == PATIENT_ROOM_IN.getValue())) {
            whereCondition.and(appointment.appointStatus.eq(searchDto.getStatus()));
        }
        if (Objects.nonNull(searchDto.getStatus()) && searchDto.getStatus() == REFERRED.getValue()) {
            whereCondition.and(appointment.referredToDepartment.isNotNull());
        }
        if (!StringUtils.isEmpty((searchDto.getSearchTerm()))) {
            BooleanBuilder termCondition = new BooleanBuilder();
            termCondition.or(appointment.registrationNo.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.departmentName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.patientName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(appointment.mobile.containsIgnoreCase(searchDto.getSearchTerm()));
            whereCondition.and(termCondition);
        }
        
        
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        final JPAQuery<PatientAppointmentView> query = new JPAQuery<>(entityManager);
        query.from(appointment)
            .orderBy(appointment.patientAppointmentNo.desc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }
    
    public Set<DoctorDeskPayload> findRoomwisePatient() {
        
        CurrentUser currentUser = currentUserProvider.getCurrentUser();
        log.info("user room : {}", currentUser.getRooms());
        
        List<DoctorRoom> rooms = roomRepository.findAllRoomWithAssignDoctor(currentUser.getRooms());
        List<String> departments = rooms.stream().map(mapper -> mapper.getDepartment()).distinct().collect(Collectors.toList());
        
        List<AppointedPatientSummary> appintmentPendingList = patientAppointmentRepository.findAppointedPatientSummaryByDepartmentAndRoom();//TODO plz use index for better performance
        Map<String,Long> patientRoom = appintmentPendingList.stream()
        					.filter(a->a.getPatients()>0)
        					.collect(Collectors.toMap(
        							e->e.getRoomNumber(), 
        							e->e.getPatients(),
        							(room1, room2)->{
        								return room1;
        							}));
        Map<String,DoctorRoom> uniroommap = new LinkedHashMap<>();
        for(DoctorRoom dc:rooms) {
        	if(uniroommap.containsKey(dc.getRoom())) {
        		uniroommap.get(dc.getRoom()).getDoctors().add(dc.getDoctor());
    		} else {
    			if(Objects.nonNull(dc.getState()) && dc.getState().equals(1)) {
    				dc.getDoctors().add(dc.getDoctor());
    			}   			
    			uniroommap.put(dc.getRoom(), dc);
    		}
        	if(patientRoom.containsKey(dc.getRoom())) {
    			dc.setPatients(patientRoom.get(dc.getRoom()));
    		}
        }
        					
        Set<DoctorDeskPayload> items = new HashSet<>();
        for (String departmentName : departments) {
            DoctorDeskPayload payload = new DoctorDeskPayload();
            payload.setDepartment(departmentName);
            Set<DoctorRoom> unqdepartmentrooms = uniroommap.entrySet().stream()
            		.filter(mapper -> mapper.getValue().getDepartment().equals(departmentName))
            		.map(mapper->mapper.getValue())
            		.distinct()
            		.collect(Collectors.toSet());
            payload.setDoctorrooms(unqdepartmentrooms);
            payload.setRooms(unqdepartmentrooms.size());
            payload.setPatients(unqdepartmentrooms.stream().mapToLong(obj -> obj.getPatients()).sum());
            items.add(payload);
        }
        
        return items;
        
    }


    public List<AppointedPatientView> searchByRoom(Long roomId, Integer page, Integer size, Integer appointmentStatus) {
        CurrentUser currentUser = currentUserProvider.getCurrentUser();
        List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Date startDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.now(), LocalTime.parse("00:00:00")));
        Date endDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.now(), LocalTime.parse("23:59:59")));
        List<AppointedPatientView> patientAppointmentList = patientAppointmentRepository.findAppointedByRoomId(startDate, endDate, roomId, appointmentStatus);
        return patientAppointmentList;
    }
    
    public void saveAppointment(com.egen.hsms.registration.dto.PatientAppointmentDto patientAppointmentDto) {
        PatientAppointment patientAppointment = new ModelMapper().map(patientAppointmentDto, PatientAppointment.class);
        patientAppointmentRepository.save(patientAppointment);
    }

    public boolean isPatientAlreadyInQueue(PatientAddedQueueDto queueDto) {
        final QPatientAppointment appointment = QPatientAppointment.patientAppointment;
        BooleanBuilder whereCondition = new BooleanBuilder();

        Date startDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.parse(queueDto.getAppointmentDate()), LocalTime.parse("00:00:00")));
        Date endDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.parse(queueDto.getAppointmentDate()), LocalTime.parse("23:59:59")));

        whereCondition.and(appointment.registration.patientUid.eq(queueDto.getPatientUid()));
        whereCondition.and(appointment.appointmentDate.between(startDate, endDate));
        whereCondition.and(appointment.department.id.eq(queueDto.getDepartmentId()));
        whereCondition.and(appointment.room.id.eq(queueDto.getRoomId()));

        final JPAQuery<QPatientAppointment> query = new JPAQuery<>(entityManager);

        return query.from(appointment)
                .where(whereCondition).fetchCount() > 1;

    }

    public boolean isDoctorAvailable(PatientAddedQueueDto queueDto) {
        final QDoctorVisitLog doctorVisitLog = QDoctorVisitLog.doctorVisitLog;
        BooleanBuilder whereCondition = new BooleanBuilder();

        Date startDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.parse(queueDto.getAppointmentDate()), LocalTime.parse("00:00:00")));
        Date endDate = DateUtility.convertToUtilDate(LocalDateTime.of(LocalDate.parse(queueDto.getAppointmentDate()), LocalTime.parse("23:59:59")));


        whereCondition.and(doctorVisitLog.createdDate.between(startDate, endDate));
        whereCondition.and(doctorVisitLog.department.id.eq(queueDto.getDepartmentId()));
        whereCondition.and(doctorVisitLog.room.id.eq(queueDto.getRoomId()));
        whereCondition.and(doctorVisitLog.state.eq(1)); // available

        final JPAQuery<QPatientAppointment> query = new JPAQuery<>(entityManager);

        long count = query.from(doctorVisitLog)
                .where(whereCondition).fetchCount();
        System.out.println("total count: "+ count);
        return query.from(doctorVisitLog)
                .where(whereCondition).fetchCount() == 1;
    }
    
    
    public PatientAppointment changeStatus(Long appointmentId, Integer appointmentStatus) {
        Optional<PatientAppointment> patientAppointmentOptional = patientAppointmentRepository
            .findById(appointmentId);
        return patientAppointmentOptional
            .map( pao -> {
                pao.setAppointStatus(AppointmentStatus.parse(appointmentStatus));
                return patientAppointmentRepository.save(pao);
            })
            .orElseThrow(() -> new RuntimeException("No data found"));
    }
    
}
