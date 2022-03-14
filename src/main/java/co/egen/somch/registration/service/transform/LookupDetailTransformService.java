package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class LookupDetailTransformService {
	
	public static LookupDetailDto mapLookupDetailDto(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto){
		return lookupDetailDto
			.setId(lookupDetail.getId())
			.setName(lookupDetail.getName())
			.setDescription(lookupDetail.getDescription())
			.setParentId(lookupDetail.getParentId())
			.setSerialNo(lookupDetail.getSerialNo())
			.setLookupDetailEnumKey(lookupDetail.getLookupDetailEnumKey())
			.setEnabled(lookupDetail.getEnabled());
	}
	
	
	public static LookupDetail mapLookupDetail(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto) {
		return lookupDetail
			.setId(lookupDetailDto.getId())
			.setName(lookupDetailDto.getName())
			.setDescription(lookupDetailDto.getDescription())
			.setParentId(lookupDetailDto.getParentId())
			.setSerialNo(lookupDetailDto.getSerialNo())
			.setLookupDetailEnumKey(lookupDetailDto.getLookupDetailEnumKey());
	}
	
	
	public static LookupDetailByLookupEnumResponse<LookupDetailDto> mapToLookupDetailByLookupEnumResponse(
		String key, List<LookupDetail> lookupDetailList) {
		
		LookupDetailByLookupEnumResponse<LookupDetailDto> lookupDetailByLookupEnumResponse
			= new LookupDetailByLookupEnumResponse<LookupDetailDto>();
		
		lookupDetailByLookupEnumResponse.setKey(key);
		
		lookupDetailByLookupEnumResponse.setList(
			lookupDetailList.stream()
				.filter(l -> l.getLookupDetailEnumKey().equals(key))
				.map(l -> mapLookupDetailDto(l, new LookupDetailDto()))
        //.sorted(Comparator.comparing(LookupDetailDto::getSerialNo))
				.collect(Collectors.toList()));
		
		return lookupDetailByLookupEnumResponse;
	}
}
