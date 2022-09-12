package co.egen.somch.registration.controller.request_dto;


import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class EmployeeRoomSearchDto {

  private String searchTerm;
  private Integer page;
  private Integer size = 10;
}
