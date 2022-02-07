package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.PatientDto;
import co.egen.somch.registration.dto.UserDto;
import co.egen.somch.registration.entity.Patient;
import co.egen.somch.registration.repository.PatientRepository;
import co.egen.somch.registration.service.transform.PatientTransformService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Optional;

@Service
@Slf4j
public class PatientService {

    private final PatientRepository patientRepository;

    @Autowired
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    
    public PatientDto savePatient(PatientDto patientDto) {
        Patient patient = PatientTransformService.mapPatient(new Patient(), patientDto);
        
        SecureRandom random = new SecureRandom();
        byte bytes[] = new byte[20];
        random.nextBytes(bytes);
        //todo singleton
        PasswordEncoder encoder = new BCryptPasswordEncoder(9, random);
        String encodedPassword= encoder.encode(patientDto.getPassword());
        patient.setPassword(encodedPassword);

        Patient savedPatient = patientRepository.save(patient);
        return PatientTransformService.mapPatientDto(savedPatient, new PatientDto());
    }
    
    public Page<UserDto> findAll(){
    	return patientRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->new ModelMapper().map(obj, UserDto.class));
    }
    
    public void removePatient(String id) {
        Optional<Patient> userOptional = patientRepository.findById(id);
        if(userOptional.isPresent()) {
            throw new NotFoundException(String.format("Patient not found with id [%s]", id));
        }
        userOptional.ifPresent(user -> {
            user.setEnabled(false);
            patientRepository.save(user);
        });
    }
    
    public Patient validateUser(String userId) {
        return patientRepository.findById(userId)
            .orElseThrow(() -> new NotFoundException(String.format("Lookup Map pk1 not found with id [%s]", userId)));
    }
    
   
}
