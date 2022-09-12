package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DepartmentRoomSearchDto {

	private List<String> departmentIdLIst;
	private List<String> roomIdList;

	private String searchTerm;
	private Integer page;
	private Integer size = 10;
}
