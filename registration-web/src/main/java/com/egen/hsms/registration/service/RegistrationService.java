package com.egen.hsms.registration.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.registration.dto.*;
import com.egen.hsms.registration.entity.QRegistration;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.RegistrationRepository;
import com.egen.hsms.utill.common.DateUtility;
import com.egen.hsms.utill.common.ObjectUtils;
import com.egen.hsms.utill.common.RandomStringGenerator;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationService {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);
    private final EntityManager entityManager;
    private final RegistrationRepository registrationRepository;

    @Autowired
    public RegistrationService(EntityManager entityManager,
                               RegistrationRepository registrationRepository) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
    }

    public String saveRegistration(RegistrationDto registrationDto) {

        Registration registration = new ModelMapper().map(registrationDto, Registration.class);
        registration.setPatientName(registrationDto
                .getRegistrationBasicDto().getPatientName());
        registration.setDob(DateUtility.getDateByPattern(registrationDto
                .getRegistrationBasicDto().getDob(), "dd/MM/yyyy"));
        registration.setAge(ObjectUtils.defaultIfNull(registrationDto
                .getRegistrationBasicDto().getAge()));
        registration.setGender(ObjectUtils.defaultIfNull(registrationDto
                .getRegistrationBasicDto().getGender()));
        registration.setBloodGroup(ObjectUtils.defaultIfNull(registrationDto
                .getRegistrationBasicDto().getBloodGroup()));
        registration.setNationalId(ObjectUtils.defaultIfNull(registrationDto
                .getRegistrationBasicDto().getNationalId()));
        registration.setMaritalStatus(ObjectUtils.defaultIfNull(registrationDto
                .getRegistrationBasicDto().getMaritalStatus()));
        
        if(Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
            registration.setNationality(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getNationality()));
            registration.setReligion(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getReligion()));
            registration.setIdentityMark(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getIdentityMark()));
            registration.setOccupation(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getOccupation()));
        }
        
        if(Objects.nonNull(registrationDto.getRegistrationCoDto())) {
            registration.setCoName(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationCoDto().getCoName()));
            registration.setCoRelationship(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationCoDto().getCoRelationship()));
        }

        if(Objects.nonNull(registrationDto.getRegistrationContactDto())) {
            registration.setPhoneNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPhoneNumber()));
            registration.setEmail(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getEmail()));
            registration.setPassportNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPassportNumber()));
            
            registration.setPresentAddressDivision(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressDivision()));
            registration.setPresentAddressDistrict(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressDistrict()));
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddressThana(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressThana()));
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddress(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddress()));
            
            registration.setPermanentAddressDivision(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddressDivision()));
            registration.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddressDistrict()));
            registration.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddressUpazila()));
            registration.setPermanentAddressThana(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddressThana()));
            registration.setPermanentAddressUpazila(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddressUpazila()));
            registration.setPermanentAddress(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddress()));
        }
        
        if(Objects.nonNull(registrationDto.getRegistrationEmergencyContactDto())) {
            registration.setEmergencyContractName(ObjectUtils.defaultIfNull(registrationDto
                     .getRegistrationEmergencyContactDto().getContactName()));
            registration.setPhoneNumber(ObjectUtils.defaultIfNull(registrationDto
                     .getRegistrationEmergencyContactDto().getPhoneNumber()));
            registration.setEmergencyContractRelationship(ObjectUtils.defaultIfNull(registrationDto
                     .getRegistrationEmergencyContactDto().getRelationship()));
            registration.setEmergencyContractAddress(ObjectUtils.defaultIfNull(registrationDto
                     .getRegistrationEmergencyContactDto().getAddress()));
        }

        registration = registrationRepository.save(registration);
        return registration.getPatientUid();
    }


    public String savePatientTicketCounter(PatientTicketCounterDto patientTicketCounterDto) {
        logger.info("**** savePatientTicketCounter *****");

        Registration registration = new ModelMapper().map(patientTicketCounterDto, Registration.class);
        registration = registrationRepository.save(registration);

        registration.setPatientUid(RandomStringGenerator.uid(registration.getId()));
        registrationRepository.save(registration);
        return registration.getPatientUid();
    }


    public RegistrationDto getRegistration(Long id) {
        logger.info("****getRegistration info by id {} *****", id);
        //Why it returns new Registration instead of through exception

        Optional<Registration> registrationOptional = registrationRepository.findById(id);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with id [%s]", id));
        }

        Registration registration = registrationOptional.get();

        RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
        registrationBasicDto.setPatientName(registration.getPatientName());
        registrationBasicDto.setDob(""+ObjectUtils.defaultIfNull(registration.getDob()));
        registrationBasicDto.setAge(ObjectUtils.defaultIfNull(registration.getAge()));
        registrationBasicDto.setGender(ObjectUtils.defaultIfNull(registration.getGender()));
        registrationBasicDto.setBloodGroup(ObjectUtils.defaultIfNull(registration.getBloodGroup()));
        registrationBasicDto.setNationalId(ObjectUtils.defaultIfNull(registration.getNationalId()));
        registrationBasicDto.setMaritalStatus(ObjectUtils.defaultIfNull(registration.getMaritalStatus()));
        registrationBasicDto.setMaritalStatus(ObjectUtils.defaultIfNull(registration.getMaritalStatus()));

        RegistrationCoDto registrationCoDto = new RegistrationCoDto();

        RegistrationOtherDto registrationOtherDto = new RegistrationOtherDto();
        registrationOtherDto.setNationality(ObjectUtils.defaultIfNull(registration.getNationality()));
        registrationOtherDto.setReligion(ObjectUtils.defaultIfNull(registration.getReligion()));
        // occupation
        registrationOtherDto.setIdentityMark(ObjectUtils.defaultIfNull(registration.getIdentityMark()));
        // co-name
        // relationship

        RegistrationContactDto registrationContactDto = new RegistrationContactDto();
        registrationContactDto.setPhoneNumber(ObjectUtils.defaultIfNull(registration.getPhoneNumber()));
        registrationContactDto.setEmail(ObjectUtils.defaultIfNull(registration.getEmail()));
        // permanent division
        // permanent upazila
        // permanent thana

        RegistrationEmergencyContactDto registrationEmergencyContactDto = new RegistrationEmergencyContactDto();
        // emergency contact name
        // emergency phone number
        // relationship
        // address

        return RegistrationDto.builder()
                .id(id)
                .registrationBasicDto(registrationBasicDto)
                .registrationOtherDto(registrationOtherDto)
                .registrationCoDto(registrationCoDto)
                .registrationContactDto(registrationContactDto)
                .registrationEmergencyContactDto(registrationEmergencyContactDto)
                .build();
    }


    public RegistrationDto getRegistrationByPatientUid(String uid) {
        logger.info("****getRegistrationByPatientUid info by uid {} *****", uid);
        //Why it return new Registration instead of through exception

        Optional<Registration> registrationOptional = registrationRepository.findByPatientUid(uid);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with uid [%s]", uid));
        }

        return RegistrationDto.builder()
                .registrationBasicDto(new RegistrationBasicDto())
                .registrationOtherDto(new RegistrationOtherDto())
                .registrationCoDto(new RegistrationCoDto())
                .registrationContactDto(new RegistrationContactDto())
                .registrationEmergencyContactDto(new RegistrationEmergencyContactDto())
                .build();
    }


    public void updateRegistration(Long id, RegistrationDto registrationDto) {

    	Objects.requireNonNull(registrationDto);
        Optional<Registration> registrationOptional = registrationRepository.findById(id);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Registration not found with id [%s]", id));
        }

        registrationOptional.ifPresent(registration -> {
            registration.setPatientName(registrationDto
                    .getRegistrationBasicDto().getPatientName());
            registration.setDob(DateUtility.getDateOrNullElse(registrationDto
                    .getRegistrationBasicDto().getDob()));
            registration.setAge(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getAge()));
            registration.setGender(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getGender()));
            registration.setBloodGroup(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getBloodGroup()));
            registration.setNationalId(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getNationalId()));
            registration.setMaritalStatus(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getMaritalStatus()));
            registration.setNationality(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getNationality()));
            registration.setReligion(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getReligion()));
  
            registration.setIdentityMark(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationOtherDto().getIdentityMark()));

            registration.setPhoneNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPhoneNumber()));
            registration.setEmail(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getEmail()));
            registration.setPassportNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPassportNumber()));
            registration.setPresentAddressDistrict(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressDistrict()));
   
            registrationRepository.save(registration);

        });
    }


    public void changePatientStatusByUid(Long id) {

        Optional<Registration> registrationOptional = registrationRepository.findById(id);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Registration not found with id [%s]", id));
        }

        registrationOptional.ifPresent(registration -> {
            registration.setStatus(0);
            registrationRepository.save(registration);
        });
    }

    public void deletePatientByUid(String id) {

        Optional<Registration> registrationOptional = registrationRepository.findByPatientUid(id);

        if (!registrationOptional.isPresent()) {
            throw new IllegalArgumentException(String
                    .format("Patient not found with uid [%s]", id));
        }

        registrationOptional.ifPresent(registration -> {
            registrationRepository.deleteById(registration.getId());
        });
    }


    public List<Registration> getPatientRegistrationList(int page, int size) {
        Pageable paging = PageRequest.of(page - 1, size, Sort.by("regDate"));
        Page<Registration> registrationPage = registrationRepository.findAll(paging);
        return registrationPage.getContent();
    }

    public List<RegistrationDto> searchPatientRegistration(String regStartDate,
                                                           String regEndDate,
                                                           String regNo,
                                                           String phone,
                                                           String bloodGroup,
                                                           String nid,
                                                           int page,
                                                           int size) {

        final JPAQuery<Registration> query = new JPAQuery<>(entityManager);
        final QRegistration registration = QRegistration.registration;
        BooleanBuilder whereCondition = new BooleanBuilder();
        //we have common dateutill on common module
        if (regStartDate != null & regEndDate != null) {
            whereCondition.or(registration.regDate.between(
                    DateUtility.getDateOrNullElse(regStartDate),
                    DateUtility.getDateOrNullElse(regEndDate)));
        }
        if (phone != null) {
            whereCondition.or(registration.phoneNumber.eq(phone));
        }
        if (bloodGroup != null) {
            whereCondition.or(registration.bloodGroup.eq(bloodGroup));
        }
        if (nid != null) {
            whereCondition.or(registration.nationalId.eq(nid));
        }
        return query.from(registration)
                .where(whereCondition)
                .offset((page - 1) * size).fetch().stream()
                .map(reg -> getRegistration(reg.getId()))
                .collect(Collectors.toList());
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
}
