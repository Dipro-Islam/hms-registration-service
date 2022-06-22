package co.egen.somch.registration.controller.response_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import lombok.Data;

import java.util.List;

@Data
public class LookupDetailByLookupEnumResponse<T> {
	
	// GENDER
	private LookupEnum key;
	
	// [{id:1, name:"male"},{id:2, name:"female"}]
	private List<T> list;
	
}
