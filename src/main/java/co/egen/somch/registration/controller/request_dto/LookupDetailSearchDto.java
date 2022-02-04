package co.egen.somch.registration.controller.request_dto;

import lombok.Data;

import java.util.List;

@Data
public class LookupDetailSearchDto {
	
	private String searchTerm;
	
	private List<String> lookupEnumKeyList;
	private Integer page;
	private Integer size = 10;
}
