package com.egen.hsms.registration.service;

import com.egen.hsms.registration.dto.RegistrationDto;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.RegistrationRepository;

import java.util.UUID;

@Service
@Transactional
public class RegistrationService {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrationService.class);

    @Autowired
    RegistrationRepository registrationRepository;

    public String savePatient(RegistrationDto registrationDto) {
        LOG.info("****savePatient(Registration registration)*****");
        Registration registration = new ModelMapper().map(registrationDto, Registration.class);
        registration.setPatientUid(UUID.randomUUID().toString());
        registrationRepository.save(registration);
        return registration.getPatientUid();
    }


    public Registration getRegistration(Long id) {
        LOG.info("****getRegistration info by id {} *****", id);
        return registrationRepository.findById(id)
                .orElse(new Registration());
    }


    public Registration getRegistrationByPatientUid(String uid) {
        LOG.info("****getRegistrationByPatientUid info by uid {} *****", uid);
        return registrationRepository.findByPatientUid(uid)
                .orElse(new Registration());
    }


}
