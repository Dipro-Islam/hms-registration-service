package co.egen.somch.registration.controller.response_dto;

import lombok.Data;

import java.util.List;

@Data
public class LookupDetailByLookupEnumResponse<T> {
	
	// GENDER
	private String key;
	
	// [{id:1, name:"male"},{id:2, name:"female"}]
	private List<T> list;
	
	/*Map<String, Object> lookupMap = new HashMap<>();
        if (uidList.contains(ApiConstants.GENDER)) {
		lookupMap.put("genderList", getLookupDetailByUid(ApiConstants.GENDER));
	}
        if (uidList.contains(ApiConstants.ADVICE)) {
		lookupMap.put("adviceList", getLookupDetailByUid(ApiConstants.ADVICE));
	}
        return lookupMap;*/
	
	
}
