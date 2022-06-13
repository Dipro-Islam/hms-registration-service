package co.egen.somch.registration.controller.request_dto;


import lombok.Data;

import java.util.List;

@Data
public class DepartmentSearchDto {
	private Boolean clinical;
	private Boolean dental;
	private Boolean medical;
	private Boolean ipd;
	private Boolean pathology;
	private Boolean radiology;
	private Boolean defaultInd;
	private Boolean cashPoint;
	private Boolean eye;
	private Boolean dispensary;
	private Boolean centralStore;
	private Boolean prescriptionStore;
	private Boolean requisitionTo;
	private String searchTerm;
	private Integer page;
	private Integer size = 10;
	private List<String> departmentIdList;
}
