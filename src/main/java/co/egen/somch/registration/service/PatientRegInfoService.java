package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.constant.ResourceStatusConstants;
import co.egen.somch.registration.controller.request_dto.EmergencyDTO;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.*;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.common.IdGenerator;
import co.egen.somch.registration.service.common.ReportService;
import co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService;
import co.egen.somch.registration.service.transform.PatientRegInfoTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientRegInfoService {

    private final PatientRegInfoRepository patientRegInfoRepository;
    private final EntityValidationService entityValidationService;
    private final ReportService reportService;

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
        PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(id);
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
        var patientRegInfo = entityValidationService.validatePatientRegInfo(id);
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



    /*public String patientProfileImageSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.PatientProfilePicture);
    }*/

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
        patientRegInfo.setRegistrationType(ResourceStatusConstants.EMERGENCY);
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

    public PatientRegInfo findByEmergencyId(String id){
        return patientRegInfoRepository.findById(id).get();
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

    public byte[] generateRegistrationSlip(String id) throws IOException {
        String jasperBuildFileLocation = "/reports/jrxml/appointment_slip_bn.jrxml";

        PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(id);
        Map<String, Object> params = new HashMap<>();
        params.put("registrationNo", patientRegInfo.getPatientRegId());
        params.put("patientName", patientRegInfo.getPatientName().toUpperCase());
        params.put("gender", ObjectUtils.defaultIfNull(patientRegInfo.getGenderName()));
        params.put("dob", "" + ObjectUtils.defaultIfNull(patientRegInfo.getDob()));
        params.put("phoneNo", ObjectUtils.defaultIfNull(patientRegInfo.getPhoneNumber()));
        params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));
        String logoPath = ResourceUtils.getFile("classpath:reports/images/somch_logo.png").getAbsolutePath();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        return reportService.generateByte(jasperBuildFileLocation, params, new JREmptyDataSource());
    }

    public byte[] generatePatientIdCard(String patientRegId) {
        String reportFilePath = "/reports/jrxml/patient_id_card.jrxml";
        Map<String, Object> params = new HashMap<>();
        try {
            PatientRegInfo patientRegInfo = entityValidationService.validatePatientRegInfo(patientRegId);
            String somchLogo = ResourceUtils.getFile("classpath:reports/images/somch_logo.png").getAbsolutePath();
            String eGenerationLogo = ResourceUtils.getFile("classpath:reports/images/eGeneration.png").getAbsolutePath();
            String marsLogo = ResourceUtils.getFile("classpath:reports/images/mars.png").getAbsolutePath();
            String frontImage = ResourceUtils.getFile("classpath:reports/images/health-card-front.png").getAbsolutePath();
            String backImage = ResourceUtils.getFile("classpath:reports/images/health-card-back.png").getAbsolutePath();
            params.put("somchLogo", ImageIO.read(new File(somchLogo)));
            params.put("eGenerationLogo", ImageIO.read(new File(eGenerationLogo)));
            params.put("marsLogo", ImageIO.read(new File(marsLogo)));
            params.put("frontImage", ImageIO.read(new File(frontImage)));
            params.put("backImage", ImageIO.read(new File(backImage)));
            params.put("issueDate", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy hh:mm a"));
            return reportService.generateByte(reportFilePath, params, new JRBeanCollectionDataSource(Collections.singleton(patientRegInfo)));
        } catch (Exception e) {
            log.error("Error in printing patient id card {}", e.getMessage());
        }
        return new byte[0];
    }

}
