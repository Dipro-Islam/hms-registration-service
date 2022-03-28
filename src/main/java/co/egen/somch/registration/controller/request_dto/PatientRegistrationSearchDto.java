package co.egen.somch.registration.controller.request_dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PatientRegistrationSearchDto {

  private LocalDate startDate;
  private LocalDate endDate;
  private String patientRegId;
  private List<String> patientRegIdList;
  private String phone;
  private String bloodGroup;
  private String nid;
  private String searchTerm;
  private Integer page;
  private Integer size = 10;
}
