package com.egen.hsms.registration.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Person;
import com.egen.hsms.common.entity.ResourceCategoryConstants;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.common.service.ResourceBucketService;
import com.egen.hsms.common.utill.DateUtility;
import com.egen.hsms.common.utill.ObjectUtils;
import com.egen.hsms.common.utill.RandomStringGenerator;
import com.egen.hsms.registration.dto.*;
import com.egen.hsms.registration.entity.QRegistration;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import net.sf.jasperreports.engine.*;
import org.apache.commons.lang.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationService {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);
    private final EntityManager entityManager;
    private final RegistrationRepository registrationRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final ResourceBucketService resourceBucketService;
    private final LookupListRepository lookupListRepository;
    private final IdGeneratorService idGeneratorService;

    @Autowired
    public RegistrationService(EntityManager entityManager,
                               RegistrationRepository registrationRepository,
                               DepartmentRepository departmentRepository,
                               UserRepository userRepository,
                               ResourceBucketService resourceBucketService,
                               LookupListRepository lookupListRepository,
                               IdGeneratorService idGeneratorService) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
        this.resourceBucketService = resourceBucketService;
        this.lookupListRepository = lookupListRepository;
        this.idGeneratorService = idGeneratorService;
    }

    public String saveRegistration(RegistrationDto registrationDto) {
        Registration registrationNew = new ModelMapper().map(registrationDto, Registration.class);
        Registration registration = mapRegistration(registrationNew, registrationDto);
        Long serviceUnitId = ObjectUtils.defaultIfNull(registrationDto.getRegistrationBasicDto().getServiceId());//what is important for this check
        if (!Objects.isNull(serviceUnitId)) {
            Department department = departmentRepository.findById(serviceUnitId).get();
            registration.setServiceId(department.getId());
            registration.setServiceName(department.getDepartmentName());
        }
        registration.setStatus(1);
        registration = registrationRepository.save(registration);
        String newRegistrationNumber = this.idGeneratorService.getNewRegistrationNumber(
                registrationDto.getRegistrationBasicDto().getDob(), registration.getId());
        registration.setPatientUid(newRegistrationNumber);
        registration.setRegDate(new Date());
        registrationRepository.save(registration);
        //@TODO we need separate function for generate unique patient id/patientUid (DONE)
        return newRegistrationNumber;
    }

    public String savePatientTicketCounter(PatientTicketCounterDto patientTicketCounterDto) {
        logger.info("**** savePatientTicketCounter *****");

        Registration registration = new ModelMapper().map(patientTicketCounterDto, Registration.class);
        registration = registrationRepository.save(registration);

        registration.setPatientUid(RandomStringGenerator.uid(registration.getId()));
        registrationRepository.save(registration);
        return registration.getPatientUid();
    }

    public void updateRegistration(String uid, RegistrationDto registrationDto) {

        Objects.requireNonNull(registrationDto);
        Registration registration = validateRegistrationByUid(uid);

        registrationDto.setId(registration.getId());
        registration = mapRegistration(registration, registrationDto);
        registration.setPatientUid(uid);
        Long serviceUnitId = ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationBasicDto().getServiceId());
        if (!Objects.isNull(serviceUnitId)) {
            Department department = departmentRepository.findById(serviceUnitId).get();
            registration.setServiceId(department.getId());
            registration.setServiceName(department.getDepartmentName());
        }
        registrationRepository.save(registration);

    }

    public void changePatientStatusByUid(Long id) {

        Optional<Registration> registrationOptional = registrationRepository.findById(id);
        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Registration not found with id [%s]", id));
        }

        registrationOptional.ifPresent(registration -> {
            registration.setStatus(0);
            registrationRepository.save(registration);
        });
    }

    public void deletePatientByUid(String id) {

        Optional<Registration> registrationOptional = registrationRepository.findByPatientUid(id);
        if (!registrationOptional.isPresent()) {
            throw new IllegalArgumentException(String.format("Patient not found with uid [%s]", id));
        }

        registrationOptional.ifPresent(registration -> {
            registrationRepository.deleteById(registration.getId());
        });
    }

    public RegistrationDto getRegistration(Long id) {
        logger.info("****getRegistration info by id {} *****", id);

        Optional<Registration> registrationOptional = registrationRepository.findById(id);
        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with id [%s]", id));
        }
        return getRegistrationDto(registrationOptional.get());
    }

    public RegistrationDto getRegistrationByPatientUid(String uid) {
        logger.info("****getRegistrationByPatientUid info by uid {} *****", uid);

        Optional<Registration> registrationOptional = registrationRepository.findByPatientUid(uid);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with uid [%s]", uid));
        }

        return getRegistrationDto(registrationOptional.get());
    }

    public List<Registration> getPatientRegistrationList(int page, int size) {
        Pageable paging = PageRequest.of(page - 1, size, Sort.by("regDate"));
        Page<Registration> registrationPage = registrationRepository.findAll(paging);
        return registrationPage.getContent();
    }

    public Page<RegistrationDto> searchPatientRegistration(String regStartDate,
                                                           String regEndDate,
                                                           String regNo,
                                                           String phone,
                                                           String bloodGroup,
                                                           Long departmentId,
                                                           String nid,
                                                           Integer page,
                                                           Integer size) {

        final QRegistration registration = QRegistration.registration;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(regStartDate) && !StringUtils.isEmpty(regEndDate)) {
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(regStartDate), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(regEndDate), LocalTime.parse("23:59:59")));
            whereCondition.or(registration.regDate.between(startDate, endDate));
        }
        if (!StringUtils.isEmpty(regNo)) {
            whereCondition.and(registration.patientUid.like("%" + regNo + "%"));
        }
        if (!StringUtils.isEmpty(phone)) {
            whereCondition.and(registration.phoneNumber.like("%" + phone + "%"));
        }
        if (!StringUtils.isEmpty(bloodGroup)) {
            whereCondition.and(registration.bloodGroup.eq(bloodGroup));
        }
        if (!Objects.isNull(departmentId)) {
            whereCondition.and(registration.serviceId.eq(departmentId));
        }
        if (!StringUtils.isEmpty(nid)) {
            whereCondition.and(registration.nationalId.like("%" + nid + "%"));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Registration> query = new JPAQuery<>(entityManager);
        query.from(registration)
                .orderBy(registration.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<RegistrationDto> registrationDtoList = query.fetch().stream().map(reg -> {
            return getRegistrationDto(reg);
        }).collect(Collectors.toList());

        return new PageImpl<>(registrationDtoList, pageable, query.fetchCount());

    }


    public Page<RegistrationDto> searchPatientRegistrationList(RegistrationSearchDto searchDto) {

        final QRegistration registration = QRegistration.registration;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchDto.getStartDate())
                && !StringUtils.isEmpty(searchDto.getEndDate())) {
            Date startDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(searchDto.getStartDate()), LocalTime.parse("00:00:00")));
            Date endDate = DateUtility.convertToUtilDate(LocalDateTime
                    .of(LocalDate.parse(searchDto.getEndDate()), LocalTime.parse("23:59:59")));
            whereCondition.or(registration.regDate.between(startDate, endDate));
        }
        if (!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
            whereCondition.and(registration.patientUid.containsIgnoreCase(searchDto.getRegistrationNo()));
        }
        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            whereCondition.and(registration.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getBloodGroup())) {
            whereCondition.and(registration.bloodGroup.eq(searchDto.getBloodGroup()));
        }
        if (!Objects.isNull(searchDto.getDepartmentId())) {
            whereCondition.and(registration.serviceId.eq(searchDto.getDepartmentId()));
        }
        if (!StringUtils.isEmpty(searchDto.getNid())) {
            whereCondition.and(registration.nationalId.containsIgnoreCase(searchDto.getNid()));
        }
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            BooleanBuilder termCondition = new BooleanBuilder();
            termCondition.or(registration.patientName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(registration.patientUid.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(registration.phoneNumber.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(registration.nationalId.containsIgnoreCase(searchDto.getSearchTerm()));
            whereCondition.and(termCondition);
        }

        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        final JPAQuery<Registration> query = new JPAQuery<>(entityManager);
        query.from(registration)
                .orderBy(registration.id.desc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<RegistrationDto> registrationDtoList = query.fetch().stream()
                .map(reg -> getRegistrationDto(reg))
                .collect(Collectors.toList());

        return new PageImpl<>(registrationDtoList, pageable, query.fetchCount());

    }


    public List<RegistrationDto> searchPatientRegistrationByPhone(String phone) {
        return registrationRepository.findByPhoneNumber(phone)
                .stream()
                .map(reg -> getRegistration(reg.getId()))
                .collect(Collectors.toList());
    }

    public List<RegistrationDto> searchPatientRegistrationByMobilOnly(String mobile) {
        return registrationRepository.findByPhoneNumberIgnoreCaseContaining(mobile)
                .stream()
                .map(reg -> getRegistration(reg.getId()))
                .collect(Collectors.toList());
    }

    public Registration mapRegistration(Registration registration, RegistrationDto registrationDto) {

        if (Objects.nonNull(registrationDto.getRegistrationBasicDto())) {
            registration.setPatientName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getPatientName()));
            registration.setPatientUid(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getPatientUid()));
            registration.setDob(DateUtility.getDateByPattern(
                    registrationDto.getRegistrationBasicDto().getDob(), "dd/MM/yyyy"));
            registration.setAge(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getAge()));
            registration.setGender(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getGender()));
            registration.setBloodGroup(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getBloodGroup()));
            registration.setNationalId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getNationalId()));
            registration.setMaritalStatus(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getMaritalStatus()));
            registration.setRegType(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getRegType()));
            registration.setServiceId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getServiceId()));
            registration.setServiceName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getServiceName()));
            registration.setProfileImageFileId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getProfileImageFileId()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
            registration.setNationality(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getNationality()));
            registration.setReligion(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getReligion()));
            registration.setIdentityMark(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getIdentityMark()));
            registration.setOccupation(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getOccupation()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationCoDto())) {
            registration.setCoName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationCoDto().getCoName()));
            registration.setCoRelationship(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationCoDto().getCoRelationship()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationContactDto())) {
            registration.setPhoneNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPhoneNumber()));
            registration.setEmail(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getEmail()));
            registration.setPassportNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPassportNumber()));

            registration.setPresentAddressDivision(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressDivision()));
            registration.setPresentAddressDistrict(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressDistrict()));
            registration.setPresentDivisionId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentDivisionId()));
            registration.setPresentDistrictId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentDistrictId()));
            registration.setPresentUpazilaId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentUpazilaId()));
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddressThana(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressThana()));
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddress()));

            registration.setPermanentDivisionId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentDivisionId()));
            registration.setPermanentDistrictId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentDistrictId()));
            registration.setPermanentUpazilaId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentUpazilaId()));
            registration.setPermanentAddressDivision(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressDivision()));
            registration.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressDistrict()));
            registration.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
            registration.setPermanentAddressThana(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressThana()));
            registration.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
            registration.setPermanentAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddress()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationEmergencyContactDto())) {
            registration.setEmergencyContractName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getContactName()));
            registration.setEmergencyContractPhoneNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getPhoneNumber()));
            registration.setEmergencyContractRelationship(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getRelationship()));
            registration.setEmergencyContractAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getAddress()));
        }

        return registration;
    }

    public RegistrationDto getRegistrationDto(Registration reg) {

        RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
        if (!Objects.isNull(reg.getServiceId())) {
            Optional<Department> serviceUnitOptional = departmentRepository.findById(reg.getServiceId());
            if (serviceUnitOptional.isPresent()) {
                registrationBasicDto.setServiceId(reg.getServiceId());
                registrationBasicDto.setServiceName(serviceUnitOptional.get().getDepartmentName());
            }
        }

        registrationBasicDto.setPatientName(reg.getPatientName());
        registrationBasicDto.setPatientUid(reg.getPatientUid());
        registrationBasicDto.setDob(DateUtility.getDateStringByPattern(reg.getDob(), "dd/MM/yyyy"));
        registrationBasicDto.setAge(ObjectUtils.defaultIfNull(reg.getAge()));
        registrationBasicDto.setGender(ObjectUtils.defaultIfNull(reg.getGender()));
        registrationBasicDto.setBloodGroup(ObjectUtils.defaultIfNull(reg.getBloodGroup()));
        registrationBasicDto.setNationalId(ObjectUtils.defaultIfNull(reg.getNationalId()));
        registrationBasicDto.setMaritalStatus(ObjectUtils.defaultIfNull(reg.getMaritalStatus()));
        registrationBasicDto.setRegType(ObjectUtils.defaultIfNull(reg.getRegType()));
        registrationBasicDto.setServiceId(ObjectUtils.defaultIfNull(reg.getServiceId()));
        registrationBasicDto.setServiceName(ObjectUtils.defaultIfNull(reg.getServiceName()));
        registrationBasicDto.setProfileImageFileId(ObjectUtils.defaultIfNull(reg.getProfileImageFileId()));

        RegistrationOtherDto registrationOtherDto = new RegistrationOtherDto();
        registrationOtherDto.setNationality(ObjectUtils.defaultIfNull(reg.getNationality()));
        registrationOtherDto.setReligion(ObjectUtils.defaultIfNull(reg.getReligion()));
        registrationOtherDto.setOccupation(ObjectUtils.defaultIfNull(reg.getOccupation()));
        registrationOtherDto.setIdentityMark(ObjectUtils.defaultIfNull(reg.getIdentityMark()));

        RegistrationCoDto registrationCoDto = new RegistrationCoDto();
        registrationCoDto.setCoName(reg.getCoName());
        registrationCoDto.setCoRelationship(reg.getCoRelationship());

        RegistrationContactDto registrationContactDto = new RegistrationContactDto();
        registrationContactDto.setPhoneNumber(ObjectUtils.defaultIfNull(reg.getPhoneNumber()));
        registrationContactDto.setEmail(ObjectUtils.defaultIfNull(reg.getEmail()));
        registrationContactDto.setPassportNumber(ObjectUtils.defaultIfNull(reg.getPassportNumber()));
        registrationContactDto.setPresentAddressDivision(ObjectUtils.defaultIfNull(reg.getPresentAddressDivision()));
        registrationContactDto.setPresentAddressDistrict(ObjectUtils.defaultIfNull(reg.getPresentAddressDistrict()));
        registrationContactDto.setPresentAddressUpazila(ObjectUtils.defaultIfNull(reg.getPresentAddressUpazila()));
        registrationContactDto.setPresentAddressThana(ObjectUtils.defaultIfNull(reg.getPresentAddressThana()));
        registrationContactDto.setPresentAddress(ObjectUtils.defaultIfNull(reg.getPresentAddress()));
        registrationContactDto.setPresentDivisionId(ObjectUtils.defaultIfNull(reg.getPresentDivisionId()));
        registrationContactDto.setPresentDistrictId(ObjectUtils.defaultIfNull(reg.getPresentDistrictId()));
        registrationContactDto.setPresentUpazilaId(ObjectUtils.defaultIfNull(reg.getPresentUpazilaId()));

        registrationContactDto.setPermanentDivisionId(ObjectUtils.defaultIfNull(reg.getPermanentDivisionId()));
        registrationContactDto.setPermanentDistrictId(ObjectUtils.defaultIfNull(reg.getPermanentDistrictId()));
        registrationContactDto.setPermanentUpazilaId(ObjectUtils.defaultIfNull(reg.getPermanentUpazilaId()));
        registrationContactDto.setPermanentAddressDivision(ObjectUtils.defaultIfNull(reg.getPermanentAddressDivision()));
        registrationContactDto.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(reg.getPermanentAddressDistrict()));
        registrationContactDto.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(reg.getPermanentAddressUpazila()));
        registrationContactDto.setPermanentAddressThana(ObjectUtils.defaultIfNull(reg.getPermanentAddressThana()));
        registrationContactDto.setPermanentAddress(ObjectUtils.defaultIfNull(reg.getPermanentAddress()));

        RegistrationEmergencyContactDto registrationEmergencyContactDto = new RegistrationEmergencyContactDto();
        registrationEmergencyContactDto.setContactName(ObjectUtils.defaultIfNull(reg.getEmergencyContractName()));
        registrationEmergencyContactDto.setPhoneNumber(ObjectUtils.defaultIfNull(reg.getEmergencyContractPhoneNumber()));
        registrationEmergencyContactDto.setRelationship(ObjectUtils.defaultIfNull(reg.getEmergencyContractRelationship()));
        registrationEmergencyContactDto.setAddress(ObjectUtils.defaultIfNull(reg.getEmergencyContractAddress()));

        return RegistrationDto.builder()
                .id(reg.getId())
                .registrationBasicDto(registrationBasicDto)
                .registrationOtherDto(registrationOtherDto)
                .registrationCoDto(registrationCoDto)
                .registrationContactDto(registrationContactDto)
                .registrationEmergencyContactDto(registrationEmergencyContactDto)
                .build();
    }


    public byte[] generateRegistrationSlip(String uid) throws JRException, IOException {

        String reportFilePath = ResourceUtils.getFile("classpath:opd/RegistrationPrintSlip.jrxml")
                .getAbsolutePath();

        String logoPath = ResourceUtils.getFile("classpath:opd/logo_somch.png")
                .getAbsolutePath();

        Registration registration = validateRegistrationByUid(uid);

        System.out.println(registration.getCreatedBy());
        System.out.println(registration.getLastModifiedBy());

        Map<String, Object> params = new HashMap<>();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        params.put("registrationNo", registration.getPatientUid());
        params.put("departmentName", registration.getServiceName());
        params.put("patientName", registration.getPatientName().toUpperCase());
        params.put("gender", ObjectUtils.defaultIfNull(registration.getGender()));
        params.put("age", "" + ObjectUtils.defaultIfNull(registration.getAge()));
        params.put("phone", ObjectUtils.defaultIfNull(registration.getPhoneNumber()));
        if (Objects.nonNull(registration.getPresentDistrictId())) {
            lookupListRepository.findById(registration.getPresentDistrictId())
                    .ifPresent(district -> {
                        params.put("district", district.getLookupListName());
                    });
        }
        if (Objects.nonNull(registration.getPresentUpazilaId())) {
            lookupListRepository.findById(registration.getPresentUpazilaId())
                    .ifPresent(district -> {
                        params.put("upazila", district.getLookupListName());
                    });
        }
        params.put("thana", ObjectUtils.defaultIfNull(registration.getPresentAddressThana()));
        params.put("address", ObjectUtils.defaultIfNull(registration.getPresentAddress()));
        getUserByRegistration(registration).ifPresent(user -> {
            params.put("preparedBy", user.getName());
        });

        //TODO userRepository findByUid using updatedby or createdby then name (DONE)

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public Registration validateRegistrationByUid(String uid) {
        return registrationRepository.findByPatientUid(uid)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient registration not found with uid [%s]", uid)));
    }

    public User validateUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup Map pk1 not found with id [%s]", userId)));
    }

    public BigInteger patientProfileImageSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstants.PatientProfilePicture);
    }

    public Optional<User> getUserByRegistration(Registration registration) {

        if (Objects.nonNull(registration.getLastModifiedBy())) {
            return userRepository.findByKeycloakUserId(registration.getLastModifiedBy());
        }
        return userRepository.findByKeycloakUserId(registration.getCreatedBy());

    }

    public byte[] getPatientProfileImage(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Registration not found with id [%s]", registrationId)));

        return resourceBucketService.getFile(registration.getProfileImageFileId(),
                ResourceCategoryConstants.PatientProfilePicture);
    }
}
