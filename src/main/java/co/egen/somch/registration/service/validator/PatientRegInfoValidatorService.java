package co.egen.somch.registration.service.validator;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientRegInfoValidatorService {

  private final EmployeeRepository employeeRepository;

  public Boolean savePatientRegInfoByPatientAccountValidation(PatientRegInfoDto patientRegInfoDto){
    if(Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName()) ){
      throw new UserInformException("Name can not be null");
    }
    if(Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName()) ){
      throw new UserInformException("Gender id or name can not be null");
    }
    if(Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())){
      throw new UserInformException("Phone number can not be null");
    }

    if(Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()) ){
      throw new UserInformException("Date of birth can not be null");
    }

    return true;
  }

  //todo patient portal > can not change fullname,nid,brn,gender,father,mother if nid or brn is verified
  public Boolean updateRegistrationByEmployeeValidation(PatientRegInfoDto patientRegInfoDto){
    if(Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto())
      || Objects.isNull(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName()) ){
      throw new UserInformException("Name can not be null");
    }

    return true;
  }
}
