package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.RoomDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class RoomWithDepartmentDto extends RoomDto {

	private List<DepartmentDto> departmentList;

/*	public RoomWithDepartmentDto(List<DepartmentDto> departmentList) {
		super();
		this.departmentList = departmentList;
	}*/

}
