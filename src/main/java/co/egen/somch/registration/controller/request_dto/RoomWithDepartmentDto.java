package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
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
