package co.egen.somch.registration.controller.request_dto;


import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeRoasterSearchDto extends SearchDto {
  private String searchTerm;
  private String id;
  private String departmentId;
  private String departmentName;
  private String wardId;
  private String wardName;
  private String employeeId;
  private String shiftId;
  private String workingAreaId;
  private LocalDate fromDate;
  private LocalDate toDate;
  private Boolean enabled;
}
