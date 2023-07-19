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

	private String id;

	private List<String> departmentIdList;
	private List<String> roomIdList;

	private List<String> departmentTypeList;   //opd ipd dental eye emergency radiology pathology laboratory;

	private String searchTerm;

	private Boolean enabled;

	private Boolean departmentEnabled;
	private Boolean roomEnabled;

	private Integer page;
	private Integer size = 10;
}
