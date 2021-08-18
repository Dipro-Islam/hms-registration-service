package com.egen.hsms.registration.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.RegistrationRepository;

@Service
@Transactional
public class RegistrationService {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrationService.class);

    @Autowired
    RegistrationRepository registrationRepository;

    public Registration savePatient(Registration registration) throws Exception{
             LOG.info("****savePatient(Registration registration)*****");
            
            return registrationRepository.save(registration);                   
    }

   

}
