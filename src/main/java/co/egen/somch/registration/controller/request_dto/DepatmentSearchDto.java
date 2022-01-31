package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

@Data
public class DepatmentSearchDto {
	
	private String searchTerm;
	private int page = 0;
	private int size = 10;
}
