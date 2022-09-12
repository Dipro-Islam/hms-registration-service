package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeBranchSearchDto extends SearchDto {
  private String employeeId;
  private String branchId;
}
