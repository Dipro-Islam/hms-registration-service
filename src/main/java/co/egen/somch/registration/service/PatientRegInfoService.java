package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.controller.request_dto.EmergencyDTO;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.Patient;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import co.egen.somch.registration.service.common.IdGenerator;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import co.egen.somch.registration.service.transform.PatientRegInfoTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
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
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoService {
    
    private final EntityManager entityManager;
    private final PatientRegInfoRepository patientRegInfoRepository;
    
    public String saveRegistration(RegistrationDto registrationDto) {
        PatientRegInfo patientRegInfo = PatientRegInfoTransformService.mapPatientRegInfo(
            new PatientRegInfo(), registrationDto);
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
        patientRegInfo = PatientRegInfoTransformService.mapPatientRegInfo(patientRegInfo, registrationDto);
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
        return patientRegInfoList.stream().map(PatientRegInfoTransformService::emergencyDTO).collect(Collectors.toList());
    }
    
    
    public PatientRegInfo validateRegistrationById(String id) {
        return patientRegInfoRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String.format("Patient registration not found with id [%s]", id)));
    }
    
    public Page<RegistrationDto> searchPatientRegistration(PatientRegistrationSearchDto searchDto) {

        Predicate predicate = PatientRegInfoPredicateService.getPatientRegInfoSearchPredicate(searchDto);

        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
                Sort.by("registrationDate").ascending());

        Page<PatientRegInfo> resultPageList = patientRegInfoRepository.findAll(predicate, pageable);

        var resultList = resultPageList.getContent().stream()
                .map(itm -> getPatientRegInfo(itm.getId()))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
    }
    
}
