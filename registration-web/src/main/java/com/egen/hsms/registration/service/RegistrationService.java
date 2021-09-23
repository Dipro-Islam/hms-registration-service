package com.egen.hsms.registration.service;

import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.ServiceUnitRepository;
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
import org.springframework.data.domain.*;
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
    private final ServiceUnitRepository serviceUnitRepository;

    @Autowired
    public RegistrationService(EntityManager entityManager,
                               RegistrationRepository registrationRepository,
                               ServiceUnitRepository serviceUnitRepository) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
        this.serviceUnitRepository = serviceUnitRepository;
    }
    
    public String saveRegistration(RegistrationDto registrationDto) {

        Registration registration = new ModelMapper().map(registrationDto, Registration.class);

        Long serviceUnitId = Objects.requireNonNull(registrationDto
                .getRegistrationBasicDto().getServiceUnitId());

        ServiceUnit serviceUnit = serviceUnitRepository.findById(serviceUnitId).get();
        registration.setServiceId(serviceUnit.getId());
        registration.setServiceName(serviceUnit.getSuName());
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
                .getRegistrationBasicDto().getMaritalStatusTxt()));
        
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
                    .getRegistrationContactDto().getPassportNo()));
            registration.setPresentDistrictId(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentDistrictId()));
            registration.setPresentAddress(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddr()));
            registration.setPresentUpazilaId(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentUpazilaId()));
            // present division
            // present upazila
            // present thana
            registration.setPermanentAddress(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPermanentAddress()));
            // permanent division
            // permanent upazila
            // permanent thana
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
        registration.setPatientUid(getNewRegistrationNumber(registrationDto
                .getRegistrationBasicDto().getDob(), registration.getId()));
        registrationRepository.save(registration);
        //@TODO we need separate function for generate unique patient id/patientUid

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

        Optional<Registration> registrationOptional = registrationRepository.findById(id);
        
        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with id [%s]", id));
        }
        
        Registration registration = registrationOptional.get();

        RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
        registrationBasicDto.setServiceId(registration.getServiceId());
        registrationBasicDto.setServiceName(registration.getServiceName());
        registrationBasicDto.setPatientName(registration.getPatientName());
        if(Objects.nonNull(registration.getDob())) {
            String dateOfBirth = registration.getDob().toString();
            registrationBasicDto.setDob(dateOfBirth.substring(0,10));
        }

        registrationBasicDto.setDob(""+ObjectUtils.defaultIfNull(registration.getDob()));
        registrationBasicDto.setAge(ObjectUtils.defaultIfNull(registration.getAge()));
        registrationBasicDto.setGender(ObjectUtils.defaultIfNull(registration.getGender()));
        registrationBasicDto.setBloodGroup(ObjectUtils.defaultIfNull(registration.getBloodGroup()));
        registrationBasicDto.setNationalId(ObjectUtils.defaultIfNull(registration.getNationalId()));

        RegistrationCoDto registrationCoDto = new RegistrationCoDto();

        RegistrationOtherDto registrationOtherDto = new RegistrationOtherDto();
        registrationOtherDto.setNationality(ObjectUtils.defaultIfNull(registration.getNationality()));
        registrationOtherDto.setReligion(ObjectUtils.defaultIfNull(registration.getReligion()));
        // occupation
        registrationOtherDto.setIdentityMark(ObjectUtils.defaultIfNull(registration.getIdentityMark()));
        // co-name
        // relationship

        RegistrationContactDto registrationContactDto = new RegistrationContactDto();
        registrationContactDto.setPhoneNumber(ObjectUtils
                .defaultIfNull(registration.getPhoneNumber()));
        registrationContactDto.setEmail(ObjectUtils
                .defaultIfNull(registration.getEmail()));
        registrationContactDto.setPassportNo(ObjectUtils
                .defaultIfNull(registration.getPassportNumber()));
        registrationContactDto.setPresentDistrictId(ObjectUtils
                .defaultIfNull(registration.getPresentDistrictId()));
        registrationContactDto.setPresentAddr(ObjectUtils
                .defaultIfNull(registration.getPresentAddress()));
        registrationContactDto.setPresentUpazilaId(ObjectUtils
                .defaultIfNull(registration.getPresentUpazilaId()));
        // present division
        // present upazila
        // present thana
        registrationContactDto.setPermanentAddress(ObjectUtils
                .defaultIfNull(registration.getPermanentAddress()));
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
                .registrationUid(registration.getPatientUid())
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

    public void updateRegistration(String uid, RegistrationDto registrationDto) {

    	Objects.requireNonNull(registrationDto);
        Optional<Registration> registrationOptional = registrationRepository
                .findByPatientUid(uid);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Registration not found with uid [%s]", uid));
        }
        
        registrationOptional.ifPresent(registration -> {

            Long serviceUnitId = Objects.requireNonNull(registrationDto
                    .getRegistrationBasicDto().getServiceUnitId());

            ServiceUnit serviceUnit = serviceUnitRepository.findById(serviceUnitId).get();

            registration.setServiceId(serviceUnit.getId());
            registration.setServiceName(serviceUnit.getSuName());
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
                    .getRegistrationBasicDto().getMaritalStatusTxt()));
            registration.setMaritalStatus(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationBasicDto().getMaritalStatusTxt()));

            if(Objects.nonNull(registrationDto.getRegistrationOtherDto()))  {
                registration.setNationality(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getNationality()));
                registration.setReligion(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getReligion()));
                // occupation
                registration.setIdentityMark(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getIdentityMark()));

                // co-name
                // relationship
            }

            if(Objects.nonNull(registrationDto.getRegistrationContactDto())) {
                registration.setPhoneNumber(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPhoneNumber()));
                registration.setEmail(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getEmail()));
                registration.setPassportNumber(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPassportNo()));
                registration.setPresentDistrictId(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPresentDistrictId()));
                registration.setPresentAddress(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPresentAddr()));
                registration.setPresentUpazilaId(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPresentUpazilaId()));
                // present division
                // present upazila
                // present thana
                registration.setPermanentAddress(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationContactDto().getPermanentAddress()));
                // permanent division
                // permanent upazila
                // permanent thana

                // emergency contact name
                // emergency phone number
                // relationship
                // address
            }

            if(Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
                registration.setNationality(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getNationality()));
                registration.setReligion(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getReligion()));

                registration.setIdentityMark(ObjectUtils.defaultIfNull(registrationDto
                        .getRegistrationOtherDto().getIdentityMark()));
            }

            registration.setPhoneNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPhoneNumber()));
            registration.setEmail(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getEmail()));
            registration.setPassportNumber(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPassportNumber()));
            registration.setPresentAddressDistrict(ObjectUtils.defaultIfNull(registrationDto
                    .getRegistrationContactDto().getPresentAddressDistrict()));
   
            registrationRepository.save(registration);

            registrationRepository.save(getRegistration(registrationDto));
        });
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
                                                           String nid,
                                                           Integer page,
                                                           Integer size) {
        
        final QRegistration registration = QRegistration.registration;
        BooleanBuilder whereCondition = new BooleanBuilder();
        //we have common dateutill on common module
        if (regStartDate != null & regEndDate != null) {
            whereCondition.or(registration.regDate.between(
                DateUtility.getDateOrNullElse(regStartDate),
                DateUtility.getDateOrNullElse(regEndDate)));
        }
//        if (phone != null) {
//            whereCondition.or(registration.phoneNumber.eq(phone));
//        }
        if (bloodGroup != null) {
            whereCondition.or(registration.bloodGroup.eq(bloodGroup));
        }
        if (nid != null) {
            whereCondition.or(registration.nationalId.eq(nid));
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
        
        return new PageImpl<RegistrationDto>(registrationDtoList, pageable, query.fetchCount()) ;
        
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
    
    public Registration getRegistration(RegistrationDto registrationDto){
        
        Registration registration = new ModelMapper().map(registrationDto, Registration.class);
    
        if(Objects.nonNull(registrationDto.getRegistrationBasicDto())) {
            registration.setPatientName(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationBasicDto().getPatientName()));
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

        }
        
        if(Objects.nonNull(registrationDto.getRegistrationOtherDto())) {
            registration.setNationality(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationOtherDto().getNationality()));
            registration.setReligion(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationOtherDto().getReligion()));
            registration.setIdentityMark(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationOtherDto().getIdentityMark()));
            registration.setOccupation(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationOtherDto().getOccupation()));
        }
    
        if(Objects.nonNull(registrationDto.getRegistrationCoDto())) {
            registration.setCoName(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationCoDto().getCoName()));
            registration.setCoRelationship(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationCoDto().getCoRelationship()));
        }
    
        if(Objects.nonNull(registrationDto.getRegistrationContactDto())) {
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
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddressThana(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationContactDto().getPresentAddressThana()));
            registration.setPresentAddressUpazila(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationContactDto().getPresentAddressUpazila()));
            registration.setPresentAddress(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationContactDto().getPresentAddress()));
        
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
    
        if(Objects.nonNull(registrationDto.getRegistrationEmergencyContactDto())) {
            registration.setEmergencyContractName(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationEmergencyContactDto().getContactName()));
            registration.setPhoneNumber(ObjectUtils.defaultIfNull(
                registrationDto .getRegistrationEmergencyContactDto().getPhoneNumber()));
            registration.setEmergencyContractRelationship(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationEmergencyContactDto().getRelationship()));
            registration.setEmergencyContractAddress(ObjectUtils.defaultIfNull(
                registrationDto.getRegistrationEmergencyContactDto().getAddress()));
        }
    
        return registration;
    }
    
    public RegistrationDto getRegistrationDto(Registration reg){
        RegistrationBasicDto registrationBasicDto = new RegistrationBasicDto();
        registrationBasicDto.setPatientName(reg.getPatientName());
        registrationBasicDto.setDob(""+ObjectUtils.defaultIfNull(reg.getDob()));
        registrationBasicDto.setAge(ObjectUtils.defaultIfNull(reg.getAge()));
        registrationBasicDto.setGender(ObjectUtils.defaultIfNull(reg.getGender()));
        registrationBasicDto.setBloodGroup(ObjectUtils.defaultIfNull(reg.getBloodGroup()));
        registrationBasicDto.setNationalId(ObjectUtils.defaultIfNull(reg.getNationalId()));
        registrationBasicDto.setRegType(ObjectUtils.defaultIfNull(reg.getRegType()));
        // service id add
    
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


    public String getNewRegistrationNumber(String date, Long id) {

        String year = date.substring(2,4); // Last two digit of year
        String month = date.substring(5,7); // two digit of month
        String day = date.substring(8,10); // two digit of day
        return new StringBuilder()
                .append("01")
                .append(year)
                .append(month)
                .append(day)
                .append(id).toString();

    }
}
