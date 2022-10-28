package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class EmployeeRoleWithEmployeeAndRoleSearchDto {

  private List<String> idList;
  private List<String> employeeIdList;
  private List<String> roleIdList;

  private Integer page;
  private Integer size = 10;

}
