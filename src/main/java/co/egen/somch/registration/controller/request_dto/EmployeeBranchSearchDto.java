package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.Data;

@Data
public class EmployeeBranchSearchDto extends SearchDto {
  private String employeeId;
  private String branchId;
}
