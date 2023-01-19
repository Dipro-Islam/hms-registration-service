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
public class RoomSearchDto {
	
	private String id;
	private List<String> idList;
	private String searchTerm;
	private List<String> departmentIdList;
	private Boolean enabled;
	private Integer page;
	private Integer size = 10;
}
