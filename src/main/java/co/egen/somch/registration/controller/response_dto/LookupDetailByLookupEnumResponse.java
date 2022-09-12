package co.egen.somch.registration.controller.response_dto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LookupDetailByLookupEnumResponse<T> {
	
	// GENDER
	private LookupEnum key;
	
	// [{id:1, name:"male"},{id:2, name:"female"}]
	private List<T> list;
	
}
