package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;

public class LookupDetailTransformService {
	
	public static LookupDetailDto mapLookupDetailDto(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto){
		return lookupDetailDto
			.setId(lookupDetail.getId())
			.setName(lookupDetail.getName())
			.setDescription(lookupDetail.getDescription())
			.setParentId(lookupDetail.getParentId())
			.setSerialNo(lookupDetail.getSerialNo())
			.setEnabled(lookupDetail.getEnabled());
	}
	
	
	public static LookupDetail mapLookupDetail(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto) {
		return lookupDetail
			.setId(lookupDetailDto.getId())
			.setName(lookupDetailDto.getName())
			.setDescription(lookupDetailDto.getDescription())
			.setParentId(lookupDetailDto.getParentId())
			.setSerialNo(lookupDetailDto.getSerialNo());
	}
}
