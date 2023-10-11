package co.egen.somch.registration.controller.request_dto;


import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DepartmentSearchDto {

  private List<String> idList;
  private List<String> nameList;

  private Boolean opd;
  private Boolean ipd;
  private Boolean dental;
  private Boolean eye;
  private Boolean emergency;
  private Boolean therapy;

  private Boolean radiology;
  private Boolean pathology;
  private Boolean laboratory;
  private Boolean bloodBank;
  private Boolean ot;
  private Boolean icu;
  private Boolean gynecology;
  private Boolean telemedicine;
  private Boolean other;

  private Boolean opdOr;
  private Boolean ipdOr;
  private Boolean dentalOr;
  private Boolean eyeOr;
  private Boolean emergencyOr;
  private Boolean therapyOr;

  private Boolean radiologyOr;
  private Boolean pathologyOr;
  private Boolean laboratoryOr;
  private Boolean bloodBankOr;
  private Boolean otOr;
  private Boolean icuOr;
  private Boolean gynecologyOr;
  private Boolean telemedicineOr;
  private Boolean otherOr;

  private Boolean defaultFlag;

  private String searchTerm;

  private Boolean onlyLaboratory;

  private Boolean enabled;

  private Integer page;
  private Integer size = 10;
  private List<String> departmentIdList;
}
