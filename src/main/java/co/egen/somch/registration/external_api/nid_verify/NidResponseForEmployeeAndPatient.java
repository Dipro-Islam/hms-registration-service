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
  private String fullName;

  private String binBrn;
  private String citizenNid;
  private String dob;
  private Integer genderCode;

  private String motherNameEnglish;
  private String motherNameBangla;

  private String fatherNameEnglish;
  private String fatherNameBangla;



}
