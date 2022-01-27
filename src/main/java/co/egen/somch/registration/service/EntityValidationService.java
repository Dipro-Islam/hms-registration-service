package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.repository.PatientRegInfoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EntityValidationService {

    private final PatientRegInfoRepository patientRegInfoRepository;

    public PatientRegInfo validateRegistrationById(String id) {
        return patientRegInfoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient registration not found with id [%s]", id)));
    }
}
