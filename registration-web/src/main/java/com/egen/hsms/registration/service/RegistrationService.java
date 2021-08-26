package com.egen.hsms.registration.service;

import com.egen.hsms.registration.dto.PatientTicketCounterDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.entity.QRegistration;
import com.egen.hsms.registration.exception.NotFoundException;
import com.egen.hsms.utill.common.DateUtility;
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

import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.RegistrationRepository;

import javax.persistence.EntityManager;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationService {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrationService.class);

    private final EntityManager entityManager;
    private final RegistrationRepository registrationRepository;


    @Autowired
    public RegistrationService(EntityManager entityManager,
                               RegistrationRepository registrationRepository) {
        this.entityManager = entityManager;
        this.registrationRepository = registrationRepository;
    }

    public String savePatient(RegistrationDto registrationDto) {
        LOG.info("****savePatient(Registration registration)*****");
        Registration registration = new ModelMapper().map(registrationDto, Registration.class);

        registration = registrationRepository.save(registration);
        registration.setPatientUid(RandomStringGenerator.uid(registration.getId()));
        registrationRepository.save(registration);
        //@TODO we need separate function for generate unique patient id/patientUid
        return registration.getPatientUid();
    }


    public String savePatientTicketCounter(PatientTicketCounterDto patientTicketCounterDto) {
        LOG.info("**** savePatientTicketCounter *****");

        Registration registration = new ModelMapper().map(patientTicketCounterDto, Registration.class);
        registration = registrationRepository.save(registration);

        registration.setPatientUid(RandomStringGenerator.uid(registration.getId()));
        registrationRepository.save(registration);
        return registration.getPatientUid();
    }


    public RegistrationDto getRegistration(Long id) {
        LOG.info("****getRegistration info by id {} *****", id);
        //Why it returns new Registration instead of through exception

        Optional<Registration> registrationOptional = registrationRepository
                .findById(id);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with id [%s]", id));
        }

        return registrationOptional.map(reg -> new ModelMapper().map(reg, RegistrationDto.class))
                .orElse(new RegistrationDto());
    }


    public RegistrationDto getRegistrationByPatientUid(String uid) {
        LOG.info("****getRegistrationByPatientUid info by uid {} *****", uid);
        //Why it return new Registration instead of through exception

        Optional<Registration> registrationOptional = registrationRepository
                .findByPatientUid(uid);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient registration not found with uid [%s]", uid));
        }

        return registrationOptional.map(reg -> new ModelMapper().map(reg, RegistrationDto.class))
                .orElse(new RegistrationDto());
    }


    public void updatePatient(String uid, RegistrationDto registrationDto) {

        Optional<Registration> registrationOptional = registrationRepository
                .findByPatientUid(uid);

        if (!registrationOptional.isPresent()) {
            throw new NotFoundException(String.format("Registration not found with patient uid [%s]", uid));
        }

        registrationOptional.ifPresent(registration -> {
            registration.setServiceNoPrefix(Optional.ofNullable(registrationDto
                    .getServiceNoPrefix()).orElse(null));
            registration.setServiceNumber(Optional.ofNullable(registrationDto
                    .getServiceNumber()).orElse(null));
            registration.setRefServiceNumber(Optional.ofNullable(registrationDto
                    .getRefServiceNumber()).orElse(null));
            registration.setPatientName(Optional.ofNullable(registrationDto
                    .getPatientName()).orElse(null));
            registration.setGender(Optional.ofNullable(registrationDto
                    .getGender()).orElse(null));
            registration.setMaritalStatus(Optional.ofNullable(registrationDto
                    .getMaritalStatus()).orElse(null));
            registration.setMaritalStatusTxt(Optional.ofNullable(registrationDto
                    .getMaritalStatusTxt()).orElse(null));
            registration.setAgeDd(Optional.ofNullable(registrationDto
                    .getAgeDd()).orElse(null));
            registration.setAgeMm(Optional.ofNullable(registrationDto
                    .getAgeMm()).orElse(null));
            registration.setAgeYy(Optional.ofNullable(registrationDto
                    .getAgeYy()).orElse(null));
            registration.setAge(Optional.ofNullable(registrationDto
                    .getAge()).orElse(null));
            registration.setDob(DateUtility.getDateOrNullElse(registrationDto.getDob()));
            registration.setBloodGroup(Optional.ofNullable(registrationDto
                    .getBloodGroup()).orElse(null));
            registration.setReligion(Optional.ofNullable(registrationDto
                    .getReligion()).orElse(null));
            registration.setFatherName(Optional.ofNullable(registrationDto
                    .getFatherName()).orElse(null));
            registration.setMotherName(Optional.ofNullable(registrationDto
                    .getMotherName()).orElse(null));
            registration.setSpouseName(Optional.ofNullable(registrationDto
                    .getSpouseName()).orElse(null));
            registration.setPassportNo(Optional.ofNullable(registrationDto
                    .getPassportNo()).orElse(null));
            registration.setNationality(Optional.ofNullable(registrationDto
                    .getNationality()).orElse(null));
            registration.setNationalId(Optional.ofNullable(registrationDto
                    .getNationalId()).orElse(null));
            registration.setEligibilityStatus(Optional.ofNullable(registrationDto
                    .getEligibilityStatus()).orElse(null));
            registration.setServiceCategory(Optional.ofNullable(registrationDto
                    .getServiceCategory()).orElse(null));

            registration.setPersonCategory(Optional.ofNullable(registrationDto
                    .getPersonCategory()).orElse(null));
            registration.setRankPkNo(Optional.ofNullable(registrationDto
                    .getRankPkNo()).orElse(null));
            registration.setCorps(Optional.ofNullable(registrationDto
                    .getCorps()).orElse(null));
            registration.setUnitPkNo(Optional.ofNullable(registrationDto
                    .getUnitPkNo()).orElse(null));
            registration.setJoiningDate(DateUtility.getDateOrNullElse(registrationDto
                    .getJoiningDate()));

            registration.setPatientType(Optional.ofNullable(registrationDto
                    .getPatientType()).orElse(null));
            registration.setPhoneTnt(Optional.ofNullable(registrationDto
                    .getPhoneTnt()).orElse(null));
            registration.setMobile1(Optional.ofNullable(registrationDto
                    .getMobile1()).orElse(null));
            registration.setMobile2(Optional.ofNullable(registrationDto
                    .getMobile2()).orElse(null));
            registration.setEmail(Optional.ofNullable(registrationDto
                    .getEmail()).orElse(null));
            registration.setNokName(Optional.ofNullable(registrationDto
                    .getNokName()).orElse(null));
            registration.setNokAddr(Optional.ofNullable(registrationDto
                    .getNokAddr()).orElse(null));
            registration.setNokRelationPkNo(Optional.ofNullable(registrationDto
                    .getNokRelationPkNo()).orElse(null));
            registration.setNokRelation(Optional.ofNullable(registrationDto
                    .getNokRelation()).orElse(null));
            registration.setNokContact(Optional.ofNullable(registrationDto
                    .getNokContact()).orElse(null));
            registration.setIdentityMark(Optional.ofNullable(registrationDto
                    .getIdentityMark()).orElse(null));
            registration.setMedicalCategory(Optional.ofNullable(registrationDto
                    .getMedicalCategory()).orElse(null));
            registration.setPresentAddr(Optional.ofNullable(registrationDto
                    .getPresentAddr()).orElse(null));
            registration.setPresentDistrict(Optional.ofNullable(registrationDto
                    .getPresentDistrict()).orElse(null));
            registration.setPermanentAddr(Optional.ofNullable(registrationDto
                    .getPermanentAddr()).orElse(null));
            registration.setPermanentDistrict(Optional.ofNullable(registrationDto
                    .getPermanentDistrict()).orElse(null));
            registration.setPastIllnessDate(DateUtility.getDateOrNullElse(registrationDto
                    .getPastIllnessDate()));
            registration.setPastIllnessDesc(Optional.ofNullable(registrationDto
                    .getPastIllnessDesc()).orElse(null));
            registration.setExpectedRetiredDate(DateUtility.getDateOrNullElse(registrationDto
                    .getExpectedRetiredDate()));
            registration.setExtendedMm(Optional.ofNullable(registrationDto
                    .getExtendedMm()).orElse(null));
            registration.setExtendedYy(Optional.ofNullable(registrationDto
                    .getExtendedYy()).orElse(null));
            registration.setPatientPhoto(Optional.ofNullable(registrationDto
                    .getPatientPhoto()).orElse(null));
            registration.setLevel1Check(Optional.ofNullable(registrationDto
                    .getLevel1Check()).orElse(null));
            registration.setLevel2Check(Optional.ofNullable(registrationDto
                    .getLevel2Check()).orElse(null));
            registration.setPatRelation(Optional.ofNullable(registrationDto
                    .getPatRelation()).orElse(null));
            registration.setRegionPkNo(Optional.ofNullable(registrationDto
                    .getRegionPkNo()).orElse(null));
            registration.setRegionName(Optional.ofNullable(registrationDto
                    .getRegionName()).orElse(null));
            registration.setSectorPkNo(Optional.ofNullable(registrationDto
                    .getSectorPkNo()).orElse(null));
            registration.setSectorName(Optional.ofNullable(registrationDto
                    .getSectorName()).orElse(null));
            registration.setDeceasedInd(Optional.ofNullable(registrationDto
                    .getDeceasedInd()).orElse(null));
            registration.setHeights(Optional.ofNullable(registrationDto
                    .getHeights()).orElse(null));
            registration.setHeightMu(Optional.ofNullable(registrationDto
                    .getHeightMu()).orElse(null));
            registration.setAppId(Optional.ofNullable(registrationDto
                    .getAppId()).orElse(null));
            registration.setStatus(Optional.ofNullable(registrationDto
                    .getStatus()).orElse(null));

            registrationRepository.save(registration);

        });
    }


    public void changePatientStatusByUid(String id) {

        Optional<Registration> registrationOptional = registrationRepository.findByPatientUid(id);

        if (!registrationOptional.isPresent()) {
            throw new IllegalArgumentException(String
                    .format("Patient not found with uid [%s]", id));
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
            whereCondition.or(registration.mobile1.eq(phone));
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
                .map(reg -> new ModelMapper().map(reg, RegistrationDto.class))
                .collect(Collectors.toList());
    }


    public List<RegistrationDto> searchPatientRegistrationByPhone(String phone) {
        return registrationRepository.findByMobile1OrMobile2OrPhoneTnt(phone, phone, phone)
                .stream()
                .map(reg -> new ModelMapper().map(reg, RegistrationDto.class))
                .collect(Collectors.toList());
    }
}
