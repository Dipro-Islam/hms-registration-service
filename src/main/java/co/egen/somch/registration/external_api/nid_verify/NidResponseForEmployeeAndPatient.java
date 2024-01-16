package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidResponseForEmployeeAndPatient {

  private String verifyToken;

  private String mobile;
  private String patientNameFromNidBrn;

  private String fullNameEnglishFromNidBrn;
  private String fullNameBanglaFromNidBrn;

  private String binBrnFromNidBrn;
  private String citizenNidFromNidBrn;
  private String dob;
  private Integer genderCode;

  private String motherNameEnglishFromNidBrn;
  private String motherNameBanglaFromNidBrn;

  private String fatherNameEnglishFromNidBrn;
  private String fatherNameBanglaFromNidBrn;

}