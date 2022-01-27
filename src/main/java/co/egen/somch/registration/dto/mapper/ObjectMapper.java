package co.egen.somch.registration.dto.mapper;

import co.egen.somch.registration.dto.EmergencyDTO;
import co.egen.somch.registration.entity.PatientRegInfo;
import org.springframework.stereotype.Component;

@Component
public class ObjectMapper {
    public EmergencyDTO emergencyDTO(PatientRegInfo patientRegInfo) {
//        ModelMapper modelMapper = new ModelMapper();
//        return modelMapper.map(patientRegInfo, EmergencyDTO.class);

        EmergencyDTO emergencyDTO = new EmergencyDTO();
        emergencyDTO.setId(patientRegInfo.getId());
        emergencyDTO.setPatientRegId(patientRegInfo.getPatientRegId());
        emergencyDTO.setPatientName(patientRegInfo.getPatientName());
        emergencyDTO.setDob(patientRegInfo.getDob().toString());
        emergencyDTO.setAge(patientRegInfo.getAge());
        emergencyDTO.setGenderName(patientRegInfo.getGenderName());
        emergencyDTO.setBloodGroupName(patientRegInfo.getBloodGroupName());
        emergencyDTO.setNationalId(patientRegInfo.getNationalId());
        emergencyDTO.setMaritalStatusName(patientRegInfo.getMaritalStatusName());
        emergencyDTO.setPhoneNumber(patientRegInfo.getPhoneNumber());
        emergencyDTO.setPresentAddressDistrict(patientRegInfo.getPresentAddressDistrict());
        emergencyDTO.setPresentAddress(patientRegInfo.getPresentAddress());
        emergencyDTO.setPermanentDistrict(patientRegInfo.getPermanentDistrictId());
        emergencyDTO.setPermanentAddress(patientRegInfo.getPermanentAddress());
        return emergencyDTO;
    }
}
