package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.constant.ResourceCategoryConstant;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.entity.Patient;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import co.egen.somch.registration.service.common.IdGenerator;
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
    
    public String saveRegistration(RegistrationDto registrationDto) {
        PatientRegInfo patientRegInfoNew = new ModelMapper().map(registrationDto, PatientRegInfo.class);
        PatientRegInfo patientRegInfo = mapRegistration(patientRegInfoNew, registrationDto);
        patientRegInfo.setEnabled(true);
        patientRegInfo.setPatientRegId(IdGenerator.patientRegIdGenerator());
        patientRegInfo = patientRegInfoRepository.save(patientRegInfo);
        return patientRegInfo.getPatientRegId();
    }
    
    /*public byte[] getPatientRegInfoProfileImage(String registrationId) {
        PatientRegInfo patientRegInfo = patientRegInfoRepository.findById(registrationId)
            .orElseThrow(()-> new NotFoundException(
                String.format("PatientRegInfo not found with id [%s]", registrationId)));
        return resourceBucketService.getFile(patientRegInfo.getProfileImageFileId(),
                                             ResourceCategoryConstant.PatientProfilePicture);
    }*/
    
    public PatientRegInfo updateRegistration(String id, RegistrationDto registrationDto) {
        PatientRegInfo patientRegInfo = validateRegistrationById(id);
        registrationDto.setId(patientRegInfo.getId());
        patientRegInfo = mapRegistration(patientRegInfo, registrationDto);
        return patientRegInfoRepository.save(patientRegInfo);
    }
    
    public void disablePatientRegInfo(String id) {
        Optional<PatientRegInfo> registrationOptional = patientRegInfoRepository.findById(id);
        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("PatientRegInfo not found with id [%s]", id));
        }
        registrationOptional.ifPresent(registration -> {
            registration.setEnabled(false);
            patientRegInfoRepository.save(registration);
        });
    }
    
    public RegistrationDto getPatientRegInfo(String id) {
        var patientRegInfo = validateRegistrationById(id);
        var registrationBasicDto = new RegistrationBasicDto();
        BeanUtils.copyProperties(patientRegInfo, registrationBasicDto);
        registrationBasicDto.setBloodGroup(patientRegInfo.getBloodGroupName());
        registrationBasicDto.setMaritalStatus(patientRegInfo.getMaritalStatusName());
        registrationBasicDto.setDob(DateUtility.getStringFromDate(patientRegInfo.getDob(), "yyyy-MM-dd"));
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
    
    public List<PatientRegInfo> getPatientRegistrationList(int page, int size) {
        Pageable paging = PageRequest.of(page - 1, size, Sort.by("regDate"));
        Page<PatientRegInfo> registrationPage = patientRegInfoRepository.findAll(paging);
        return registrationPage.getContent();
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
            patientRegInfo.setRegistrationDate(Objects.requireNonNullElse(
                registrationDto.getRegistrationBasicDto().getRegistrationDate(), LocalDate.now()));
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
    
    public byte[] generateRegistrationSlip(String id) throws JRException, IOException {
        String reportFilePath = ResourceUtils
            .getFile("classpath:opd/RegistrationPrintSlip.jrxml").getAbsolutePath();
        String logoPath = ResourceUtils.getFile("classpath:opd/logo_somch.png")
            .getAbsolutePath();
        PatientRegInfo patientRegInfo = validateRegistrationById(id);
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
    
    public PatientRegInfo saveEmergencyPatientRegInfo(EmergencyDTO emergencyDTO) {
        PatientRegInfo patientRegInfo;
        if (emergencyDTO.getId() == null || emergencyDTO.getId().equals("")) {
            /*new record insert for new patient*/
            patientRegInfo = new PatientRegInfo();
            patientRegInfo.setPatientRegId(IdGenerator.patientRegIdGenerator());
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
    
    // todo Pagination
    public List<EmergencyDTO> getAllEmergencyList() {
        List<PatientRegInfo> patientRegInfoList = patientRegInfoRepository.findAll();
        return patientRegInfoList.stream().map(PatientRegInfoService::emergencyDTO).collect(Collectors.toList());
    }
    
    public static  EmergencyDTO emergencyDTO(PatientRegInfo patientRegInfo) {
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
            .orElseThrow(() -> new NotFoundException(String.format("Patient registration not found with id [%s]", id)));
    }
    
    public Page<RegistrationDto> searchPatientRegistration(String regStartDate,
                                                           String regEndDate,
                                                           String patientRegId,
                                                           String phone,
                                                           String bloodGroup,
                                                           String departmentId,
                                                           String nid,
                                                           Integer page,
                                                           Integer size) {
        final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (StringUtils.isNotEmpty(regStartDate)
            && !StringUtils.isNotEmpty(regEndDate)) {
            //todo use dateUtility
            whereCondition.or(qPatientRegInfo.createdDate.between(
                LocalDateTime.of(LocalDate.parse(regStartDate), LocalTime.parse("00:00:00")),
                LocalDateTime.of(LocalDate.parse(regEndDate), LocalTime.parse("23:59:59"))));
        }
        if (StringUtils.isNotEmpty(patientRegId)) {
            whereCondition.and(qPatientRegInfo.patientRegId.like("%" + patientRegId + "%"));
        }
        if (StringUtils.isNotEmpty(phone)) {
            whereCondition.and(qPatientRegInfo.phoneNumber.like("%" + phone + "%"));
        }
        if (StringUtils.isNotEmpty(bloodGroup)) {
            whereCondition.and(qPatientRegInfo.bloodGroupId.eq(bloodGroup));
        }
        if (StringUtils.isNotEmpty(nid)) {
            whereCondition.and(qPatientRegInfo.nationalId.like("%" + nid + "%"));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
        query.from(qPatientRegInfo)
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        List<RegistrationDto> registrationDtoList = query.fetch().stream().map(this::getRegistrationDto)
            .collect(Collectors.toList());
        return new PageImpl<>(registrationDtoList, pageable, query.fetchCount());
    }
    
}
