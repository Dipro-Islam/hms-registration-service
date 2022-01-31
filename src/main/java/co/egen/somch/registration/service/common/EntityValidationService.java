package co.egen.somch.registration.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Slf4j
@AllArgsConstructor
public class EntityValidationService {

    private final RoomRepository roomRepository;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;
    private final PatientRegInfoRepository patientRegInfoRepository;
    private final LookupDetailRepository lookupDetailRepository;

    public Department validateDepartment(String id) {
        Objects.requireNonNull(id);
        return departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id: [%s]", id)));
    }

    public Room validateRoom(String id) {
        Objects.requireNonNull(id);
        return roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id: [%s]", id)));
    }

    public Patient validatePatient(String id) {
        Objects.requireNonNull(id);
        return patientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id: [%s]", id)));
    }

    public PatientRegInfo validatePatientRegInfo(String id) {
        Objects.requireNonNull(id);
        return patientRegInfoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient Registration not found with id: [%s]", id)));
    }

    public LookupDetail validateLookupDetail(String id) {
        Objects.requireNonNull(id);
        return lookupDetailRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup not found with id: [%s]", id)));
    }

}
