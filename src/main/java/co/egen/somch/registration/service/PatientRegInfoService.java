package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.config.AutoGenerator;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.entity.Patient;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import org.apache.commons.lang.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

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

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoService {

    private final EntityManager entityManager;
    private final PatientRegInfoRepository patientRegInfoRepository;
    private final EntityValidationService entityValidationService;

    public String saveRegistration(RegistrationDto registrationDto) {
        PatientRegInfo patientRegInfoNew = new ModelMapper().map(registrationDto, PatientRegInfo.class);
        PatientRegInfo patientRegInfo = mapRegistration(patientRegInfoNew, registrationDto);
        patientRegInfo.setEnabled(true);
        //todo implement patient reg id generator algorithm
        patientRegInfo.setPatientRegId("");
        patientRegInfo = patientRegInfoRepository.save(patientRegInfo);
        return patientRegInfo.getPatientRegId();
    }

    public void updateRegistration(String uid, RegistrationDto registrationDto) {
        Objects.requireNonNull(registrationDto);
        PatientRegInfo patientRegInfo = entityValidationService.validateRegistrationById(uid);
        registrationDto.setId(patientRegInfo.getId());
        patientRegInfo = mapRegistration(patientRegInfo, registrationDto);
        patientRegInfo.setPatientRegId(uid);
        String departmentId = ObjectUtils.defaultIfNull(registrationDto.getRegistrationBasicDto().getDepartmentId());
        patientRegInfoRepository.save(patientRegInfo);
    }

    public void changePatientStatusByUid(String id) {
        Optional<PatientRegInfo> registrationOptional = patientRegInfoRepository.findById(id);
        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("PatientRegInfo not found with id [%s]", id));
        }
        registrationOptional.ifPresent(registration -> {
            registration.setEnabled(false);
            patientRegInfoRepository.save(registration);
        });
    }

    public void deletePatientByUid(String id) {
        /*Optional<PatientRegInfo> registrationOptional = patientRegInfoRepository.findByPatientUid(id);
        if (!registrationOptional.isPresent()) {
            throw new IllegalArgumentException(String.format("Patient not found with uid [%s]", id));
        }
        registrationOptional.ifPresent(registration -> {
            patientRegInfoRepository.deleteById(registration.getId());
        });*/
    }

    public RegistrationDto getRegistration(String id) {

        var patientRegInfo = entityValidationService.validateRegistrationById(id);

        var registrationBasicDto = new RegistrationBasicDto();
        BeanUtils.copyProperties(patientRegInfo, registrationBasicDto);
        registrationBasicDto.setBloodGroup(patientRegInfo.getBloodGroupName());
        registrationBasicDto.setMaritalStatus(patientRegInfo.getMaritalStatusName());
        registrationBasicDto.setDob(DateUtility.getStringFromDate(patientRegInfo.getDob(),"yyyy-MM-dd"));
        var registrationOtherDto = new RegistrationOtherDto();
        BeanUtils.copyProperties(patientRegInfo, registrationOtherDto);
        registrationOtherDto.setNationality(patientRegInfo.getNationalityName());
        registrationOtherDto.setReligion(patientRegInfo.getReligionName());

        var registrationCoDto = new RegistrationCoDto();
        BeanUtils.copyProperties(patientRegInfo, registrationCoDto);

        var registrationContactDto = new RegistrationContactDto();
        BeanUtils.copyProperties(patientRegInfo, registrationContactDto);

        var registrationEmergencyContactDto = new RegistrationEmergencyContactDto();
        BeanUtils.copyProperties(patientRegInfo, registrationEmergencyContactDto);
        registrationEmergencyContactDto.setContactName(patientRegInfo.getEmergencyContractName());
        registrationEmergencyContactDto.setAddress(patientRegInfo.getEmergencyContractAddress());
        registrationEmergencyContactDto.setRelationship(patientRegInfo.getEmergencyContractRelationship());
        registrationEmergencyContactDto.setPhoneNumber(patientRegInfo.getEmergencyContractPhoneNumber());


        return RegistrationDto.builder()
                .id(id)
                .registrationBasicDto(registrationBasicDto)
                .registrationOtherDto(registrationOtherDto)
                .registrationCoDto(registrationCoDto)
                .registrationContactDto(registrationContactDto)
                .registrationEmergencyContactDto(registrationEmergencyContactDto)
                .enabled(patientRegInfo.getEnabled())
                .build();
    }

    public RegistrationDto getRegistrationByPatientUid(String uid) {

        return null;
    }

    public List<PatientRegInfo> getPatientRegistrationList(int page, int size) {
        Pageable paging = PageRequest.of(page - 1, size, Sort.by("regDate"));
        Page<PatientRegInfo> registrationPage = patientRegInfoRepository.findAll(paging);
        return registrationPage.getContent();
    }

    public Page<RegistrationDto> searchPatientRegistration(String regStartDate,
                                                           String regEndDate,
                                                           String regNo,
                                                           String phone,
                                                           String bloodGroup,
                                                           String departmentId,
                                                           String nid,
                                                           Integer page,
                                                           Integer size) {
        final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(regStartDate) && !StringUtils.isEmpty(regEndDate)) {
            //todo: need to use co.egen.somch.common.utill functions for Localdate
            whereCondition.or(qPatientRegInfo.createdDate.between(
                    LocalDateTime.of(LocalDate.parse(regStartDate), LocalTime.parse("00:00:00")),
                    LocalDateTime.of(LocalDate.parse(regEndDate), LocalTime.parse("23:59:59"))));
        }
        if (!StringUtils.isEmpty(regNo)) {
            whereCondition.and(qPatientRegInfo.patientRegId.like("%" + regNo + "%"));
        }
        if (!StringUtils.isEmpty(phone)) {
            whereCondition.and(qPatientRegInfo.phoneNumber.like("%" + phone + "%"));
        }
        if (!StringUtils.isEmpty(bloodGroup)) {
            whereCondition.and(qPatientRegInfo.bloodGroupId.eq(bloodGroup));
        }
        if (!StringUtils.isEmpty(nid)) {
            whereCondition.and(qPatientRegInfo.nationalId.like("%" + nid + "%"));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
        query.from(qPatientRegInfo)
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<RegistrationDto> registrationDtoList = query.fetch().stream().map(reg -> {
            return getRegistrationDto(reg);
        }).collect(Collectors.toList());
        return new PageImpl<>(registrationDtoList, pageable, query.fetchCount());
    }

    public Page<RegistrationDto> searchPatientRegistrationList(RegistrationSearchDto searchDto) {
        final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getStartDate())
                && !StringUtils.isEmpty(searchDto.getEndDate())) {
            //todo: need to use co.egen.somch.common.utill functions for date
            whereCondition.or(qPatientRegInfo.createdDate.between(
                    LocalDateTime.of(LocalDate.parse(searchDto.getStartDate()), LocalTime.parse("00:00:00")),
                    LocalDateTime.of(LocalDate.parse(searchDto.getEndDate()), LocalTime.parse("23:59:59"))));
        }
        if (!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
            whereCondition.and(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getRegistrationNo()));
        }
        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            whereCondition.and(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getBloodGroup())) {
            whereCondition.and(qPatientRegInfo.bloodGroupId.eq(searchDto.getBloodGroup()));
        }
        if (!StringUtils.isEmpty(searchDto.getNid())) {
            whereCondition.and(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getNid()));
        }
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            BooleanBuilder termCondition = new BooleanBuilder();
            termCondition.or(qPatientRegInfo.patientName.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getSearchTerm()));
            termCondition.or(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getSearchTerm()));
            whereCondition.and(termCondition);
        }
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
        query.from(qPatientRegInfo)
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<RegistrationDto> registrationDtoList = query.fetch().stream()
                .map(reg -> getRegistrationDto(reg))
                .collect(Collectors.toList());
        return new PageImpl<>(registrationDtoList, pageable, query.fetchCount());
    }

    public List<RegistrationDto> searchPatientRegistrationByPhone(String phone) {
        /*return patientRegInfoRepository.findByPhoneNumber(phone)
                .stream()
                .map(reg -> getRegistration(reg.getId()))
                .collect(Collectors.toList());*/
        return null;
    }

    public List<RegistrationDto> searchPatientRegistrationByMobilOnly(String mobile) {
        /*return patientRegInfoRepository.findByPhoneNumberIgnoreCaseContaining(mobile)
                .stream()
                .map(reg -> getRegistration(reg.getId()))
                .collect(Collectors.toList());*/
        return null;
    }

    public PatientRegInfo mapRegistration(PatientRegInfo patientRegInfo, RegistrationDto registrationDto) {
        if (Objects.nonNull(registrationDto.getRegistrationBasicDto())) {
            patientRegInfo.setPatientName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getPatientName()));
            patientRegInfo.setPatientRegId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getPatientUid()));
            patientRegInfo.setDob(ObjectUtils.defaultIfNull(
                    LocalDate.parse(registrationDto.getRegistrationBasicDto().getDob())));
            patientRegInfo.setAge(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getAge()));
            patientRegInfo.setGenderId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getGenderId()));
            patientRegInfo.setGenderName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getGenderName()));
            patientRegInfo.setBloodGroupName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getBloodGroup()));
            patientRegInfo.setNationalId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getNationalId()));
            patientRegInfo.setMaritalStatusName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationBasicDto().getMaritalStatus()));
            patientRegInfo.setRegistrationDate(Objects.requireNonNullElse(registrationDto
                    .getRegistrationBasicDto().getRegistrationDate(), LocalDate.now()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
            patientRegInfo.setNationalityName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getNationality()));
            patientRegInfo.setReligionName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getReligion()));
            patientRegInfo.setIdentityMark(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getIdentityMark()));
            patientRegInfo.setOccupation(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationOtherDto().getOccupation()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationCoDto())) {
            patientRegInfo.setCoName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationCoDto().getCoName()));
            patientRegInfo.setCoRelationship(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationCoDto().getCoRelationship()));
        }

        if (Objects.nonNull(registrationDto.getRegistrationContactDto())) {
            patientRegInfo.setPhoneNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPhoneNumber()));
            patientRegInfo.setEmail(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getEmail()));
            patientRegInfo.setPassportNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPassportNumber()));

            patientRegInfo.setPresentAddressDivision(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressDivision()));
            patientRegInfo.setPresentAddressDistrict(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressDistrict()));
            patientRegInfo.setPresentDivisionId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentDivisionId()));
            patientRegInfo.setPresentDistrictId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentDistrictId()));
            patientRegInfo.setPresentUpazilaId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentUpazilaId()));
            patientRegInfo.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            patientRegInfo.setPresentAddressThana(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressThana()));
            patientRegInfo.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            patientRegInfo.setPresentAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPresentAddress()));

            patientRegInfo.setPermanentDivisionId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentDivisionId()));
            patientRegInfo.setPermanentDistrictId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentDistrictId()));
            patientRegInfo.setPermanentUpazilaId(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentUpazilaId()));
            patientRegInfo.setPermanentAddressDivision(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressDivision()));
            patientRegInfo.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressDistrict()));
            patientRegInfo.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
            patientRegInfo.setPermanentAddressThana(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressThana()));
            patientRegInfo.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddressUpazila()));
            patientRegInfo.setPermanentAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationContactDto().getPermanentAddress()));
        }
        if (Objects.nonNull(registrationDto.getRegistrationEmergencyContactDto())) {
            patientRegInfo.setEmergencyContractName(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getContactName()));
            patientRegInfo.setEmergencyContractPhoneNumber(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getPhoneNumber()));
            patientRegInfo.setEmergencyContractRelationship(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getRelationship()));
            patientRegInfo.setEmergencyContractAddress(ObjectUtils.defaultIfNull(
                    registrationDto.getRegistrationEmergencyContactDto().getAddress()));
        }
        return patientRegInfo;
    }

    public RegistrationDto getRegistrationDto(PatientRegInfo reg) {
        //todo: need to use co.egen.somch.common.utill functions for date
        RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
        registrationBasicDto.setPatientName(reg.getPatientName());
        registrationBasicDto.setPatientUid(reg.getPatientRegId());
        registrationBasicDto.setDob(DateUtility.getStringFromDate(reg.getDob(),"yyyy-MM-dd"));
        registrationBasicDto.setAge(ObjectUtils.defaultIfNull(reg.getAge()));

        RegistrationOtherDto registrationOtherDto = new RegistrationOtherDto();
        registrationOtherDto.setNationality(ObjectUtils.defaultIfNull(reg.getNationalityId()));
        registrationOtherDto.setReligion(ObjectUtils.defaultIfNull(reg.getReligionId()));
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
        String reportFilePath = ResourceUtils
                .getFile("classpath:opd/RegistrationPrintSlip.jrxml").getAbsolutePath();
        String logoPath = ResourceUtils.getFile("classpath:opd/logo_somch.png")
                .getAbsolutePath();
        PatientRegInfo patientRegInfo = validateRegistrationByUid(uid);
        System.out.println(patientRegInfo.getCreatedBy());
        System.out.println(patientRegInfo.getLastModifiedBy());
        Map<String, Object> params = new HashMap<>();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        params.put("registrationNo", patientRegInfo.getPatientRegId());
        params.put("departmentName", "");
        params.put("patientName", patientRegInfo.getPatientName().toUpperCase());
        params.put("gender", ObjectUtils.defaultIfNull(patientRegInfo.getGenderName()));
        params.put("age", "" + ObjectUtils.defaultIfNull(patientRegInfo.getAge()));
        params.put("phone", ObjectUtils.defaultIfNull(patientRegInfo.getPhoneNumber()));
        /*if (Objects.nonNull(patientRegInfo.getPresentDistrictId())) {
            lookupDetailRepository.findById(patientRegInfo.getPresentDistrictId())
                    .ifPresent(ld -> {
                        params.put("district", ld.getName());
                    });
        }
        if (Objects.nonNull(patientRegInfo.getPresentUpazilaId())) {
            lookupDetailRepository.findById(patientRegInfo.getPresentUpazilaId())
                    .ifPresent(ld -> {
                        params.put("upazila", ld.getName());
                    });
        }*/
        params.put("thana", ObjectUtils.defaultIfNull(patientRegInfo.getPresentAddressThana()));
        params.put("address", ObjectUtils.defaultIfNull(patientRegInfo.getPresentAddress()));
        getUserByRegistration(patientRegInfo).ifPresent(patient -> {
            params.put("preparedBy", patient.getName());
        });
        //TODO userRepository findByUid using updatedby or createdby then name (DONE)
        JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public PatientRegInfo validateRegistrationByUid(String uid) {
        /*return patientRegInfoRepository.findByPatientUid(uid)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient registration not found with uid [%s]", uid)));*/
        return null;
    }

    /*public String patientProfileImageSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.PatientProfilePicture);
    }*/

    public Optional<Patient> getUserByRegistration(PatientRegInfo patientRegInfo) {
        /*if (Objects.nonNull(patientRegInfo.getLastModifiedBy())) {
            return userRepository.findByKeycloakUserId(patientRegInfo.getLastModifiedBy());
        }
        return userRepository.findByKeycloakUserId(patientRegInfo.getCreatedBy());*/
        return null;
    }

    /*public byte[] getPatientProfileImage(String registrationId) {
        PatientRegInfo patientRegInfo = patientRegInfoRepository.findById(registrationId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("PatientRegInfo not found with id [%s]", registrationId)));
        return resourceBucketService.getFile(patientRegInfo.getProfileImageFileId(),
                                             ResourceCategoryConstant.PatientProfilePicture);
    }*/

    public PatientRegInfo emergencyRegistration(EmergencyDTO emergencyDTO) {
        PatientRegInfo patientRegInfo = null;
        if (emergencyDTO.getId() == null || emergencyDTO.getId().equals("")) {
            /*new record insert for new patient*/
            patientRegInfo = new PatientRegInfo();
            patientRegInfo.setPatientRegId(AutoGenerator.autoGeneratedPatientNumber());
        } else {
            /*update patient record*/
            patientRegInfo = patientRegInfoRepository.findById(emergencyDTO.getId()).get();
        }
        patientRegInfo.setPatientName(emergencyDTO.getPatientName());
        patientRegInfo.setDob(LocalDate.now());
        patientRegInfo.setAge(emergencyDTO.getAge());
        patientRegInfo.setGenderName(emergencyDTO.getGenderName());
        patientRegInfo.setBloodGroupName(emergencyDTO.getBloodGroupName());
        patientRegInfo.setNationalId(emergencyDTO.getNationalId());
        patientRegInfo.setMaritalStatusName(emergencyDTO.getMaritalStatusName());
        patientRegInfo.setPhoneNumber(emergencyDTO.getPhoneNumber());
        patientRegInfo.setPresentAddressDistrict(emergencyDTO.getPresentAddressDistrict());
        patientRegInfo.setPresentAddress(emergencyDTO.getPresentAddress());
        patientRegInfo.setPermanentDistrictId(emergencyDTO.getPermanentDistrict());
        patientRegInfo.setPermanentAddress(emergencyDTO.getPermanentAddress());
        patientRegInfoRepository.save(patientRegInfo);
        return patientRegInfo;
    }

    public List<EmergencyDTO> getAllEmergencyList() { // It need to be Pagination
        List<PatientRegInfo> patientRegInfoList = patientRegInfoRepository.findAll();
        List<EmergencyDTO> emergencyDTOList = patientRegInfoList.stream().map(PatientRegInfoService::emergencyDTO).collect(Collectors.toList());
        return emergencyDTOList;
    }

    public List<EmergencyDTO> searchingToEmergencyList() {
        return null;
    }


    public static  EmergencyDTO emergencyDTO(PatientRegInfo patientRegInfo) {
//        ModelMapper modelMapper = new ModelMapper();
//        return modelMapper.map(patientRegInfo, EmergencyDTO.class);

        EmergencyDTO emergencyDTO = new EmergencyDTO();
        emergencyDTO.setId(patientRegInfo.getId());
        emergencyDTO.setPatientRegId(patientRegInfo.getPatientRegId());
        emergencyDTO.setPatientName(patientRegInfo.getPatientName());
        emergencyDTO.setDob(patientRegInfo.getDob().toString());
        emergencyDTO.setAge(patientRegInfo.getAge());
        emergencyDTO.setGenderName(patientRegInfo.getGenderName());
        emergencyDTO.setBloodGroupName(patientRegInfo.getBloodGroupName());
        emergencyDTO.setNationalId(patientRegInfo.getNationalId());
        emergencyDTO.setMaritalStatusName(patientRegInfo.getMaritalStatusName());
        emergencyDTO.setPhoneNumber(patientRegInfo.getPhoneNumber());
        emergencyDTO.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
        emergencyDTO.setPresentAddress(patientRegInfo.getPresentAddress());
        emergencyDTO.setPermanentDistrict(patientRegInfo.getPermanentDistrictId());
        emergencyDTO.setPermanentAddress(patientRegInfo.getPermanentAddress());
        return emergencyDTO;
    }

    
    public PatientRegInfo validateRegistrationById(String id) {
        return patientRegInfoRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String
                                                         .format("Patient registration not found with id [%s]", id)));
    }
}
