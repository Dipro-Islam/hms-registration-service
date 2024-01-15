package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class CitizenData {

  private String mobile;
  private String fullName_English;
  private String bin_BRN;
  private String citizen_nid;
  private String dob;
  private Integer gender;
  private String presentHouseholdNoText;

  private PermanentHouseholdNo permanentHouseholdNo;
  private PresentHouseholdNo presentHouseholdNo;

  private String fullName_Bangla;
  private String motherName_English;
  private String motherName_Bangla;
  private String fatherName_English;
  private String fatherName_Bangla;
  private String permanentHouseholdNoText;

}
