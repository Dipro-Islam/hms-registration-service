package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.registration.service.enums.PatientCategoryEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientRegistrationSearchDto {

  private String id;
  private List<String> idList;
  private LocalDate startDate;
  private LocalDate endDate;
  private String patientRegId;
  private String dghsHealthId;
  private String phone;
  private String email;
  private String bloodGroup;
  private String nid;
  private String dob;
  private Boolean isJhonDoe;
  private String patientAccountId;
  private RegistrationTypeEnum registrationTypeEnumKey;
  private PatientTypeEnum patientTypeEnumKey;
  private PatientCategoryEnum patientCategory;
  private String searchTerm;
  private List<String> patientRegIdList;
  private List<PatientTypeEnum> patientTypeEnumKeyList;

  private List<PatientTypeEnum> privilegePatientTypeList;
  private String patientRegistrationStatus;

  private Integer page;
  private Integer size = 10;
}
