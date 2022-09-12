package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RoomWithDepartmentDto extends RoomDto {

	private List<DepartmentDto> departmentList;

/*	public RoomWithDepartmentDto(List<DepartmentDto> departmentList) {
		super();
		this.departmentList = departmentList;
	}*/

}
