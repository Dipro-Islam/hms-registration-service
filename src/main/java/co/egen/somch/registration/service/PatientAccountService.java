package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.PatientAccountDto;
import co.egen.somch.registration.dto.UserDto;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.repository.PatientAccountRepository;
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
public class PatientAccountService {

    private final PatientAccountRepository patientAccountRepository;

    @Autowired
    public PatientAccountService(PatientAccountRepository patientAccountRepository) {
        this.patientAccountRepository = patientAccountRepository;
    }
    
    public PatientAccountDto savePatient(PatientAccountDto patientAccountDto) {
        PatientAccount patientAccount = PatientTransformService.mapPatient(new PatientAccount(), patientAccountDto);
        
        SecureRandom random = new SecureRandom();
        byte bytes[] = new byte[20];
        random.nextBytes(bytes);
        //todo singleton
        PasswordEncoder encoder = new BCryptPasswordEncoder(9, random);
        String encodedPassword= encoder.encode(patientAccountDto.getPassword());
        patientAccount.setPassword(encodedPassword);

        PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
        return PatientTransformService.mapPatientDto(savedPatientAccount, new PatientAccountDto());
    }
    
    public Page<UserDto> findAll(){
    	return patientAccountRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->new ModelMapper().map(obj, UserDto.class));
    }
    
    public void removePatient(String id) {
        Optional<PatientAccount> userOptional = patientAccountRepository.findById(id);
        if(userOptional.isPresent()) {
            throw new NotFoundException(String.format("PatientAccount not found with id [%s]", id));
        }
        userOptional.ifPresent(user -> {
            user.setEnabled(false);
            patientAccountRepository.save(user);
        });
    }
    
    public PatientAccount validateUser(String userId) {
        return patientAccountRepository.findById(userId)
            .orElseThrow(() -> new NotFoundException(String.format("Lookup Map pk1 not found with id [%s]", userId)));
    }
    
   
}
