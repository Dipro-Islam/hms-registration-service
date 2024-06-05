package co.egen.somch.registration.dto.report;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRoasterDetailReportDto {
  private String employeeName;
  private String designation;
  private String contactNumber;
}
