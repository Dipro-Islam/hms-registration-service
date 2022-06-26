package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import lombok.Data;

import java.util.List;

@Data
public class LookupDetailSearchDto {
	
	private String searchTerm;
	
	private List<LookupEnum> lookupEnumKeyList;
	private Integer page;
	private Integer size = 10;
}
