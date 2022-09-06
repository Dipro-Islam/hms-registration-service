package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientRegistrationSearchDto {

  private String id;
  private List<String> idList;
  private LocalDate startDate;
  private LocalDate endDate;
  private String patientRegId;
  private String phone;
  private String email;
  private String bloodGroup;
  private String nid;
  private String dob;
  private String patientAccountId;
  private RegistrationTypeEnum registrationTypeEnumKey;
  private PatientTypeEnum patientTypeEnumKey;
  private String searchTerm;
  private List<String> patientRegIdList;
  private List<PatientTypeEnum> patientTypeEnumKeyList;

  private List<PatientTypeEnum> privilegePatientTypeList;

  private Integer page;
  private Integer size = 10;
}
