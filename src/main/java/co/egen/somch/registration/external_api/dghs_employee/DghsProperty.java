package co.egen.somch.registration.external_api.dghs_employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DghsProperty {

  private String maritalStatus;
  private Integer freedomFighter;
  private String tribial;
  private String qualification;
  private String category;
  private String discipline;
  private String department;
  private String attendanceid;
  private String professionalDiscipline;
  private String designation;
  private String designationBdProfessionalCategory;
  private String designationDiscipline;
//  private List<String> machineid;
//  private List<String> additionalroledetails;

}
