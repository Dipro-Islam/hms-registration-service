package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoOtherDto {

//    private String nationality;
//    private String religion;
//    private String occupation;
//    private String identityMark;

    private String nationalityId;
    private String nationalityName;
    private String religionId;
    private String religionName;
    private String occupation;
    private String identityMark;

}
