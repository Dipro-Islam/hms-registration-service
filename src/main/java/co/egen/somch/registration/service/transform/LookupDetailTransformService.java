package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.enums.LookupEnum;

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
			.setParentName(lookupDetail.getParentLookupDetail() == null?"":lookupDetail.getParentLookupDetail().getName())
			.setParentKey(lookupDetail.getParentLookupDetail() == null?"":lookupDetail.getParentLookupDetail().getLookupEnumKey().getValue().toUpperCase())
			.setSerialNo(lookupDetail.getSerialNo())
			.setLookupEnumKey(lookupDetail.getLookupEnumKey())
			.setLookupEnumValue(lookupDetail.getLookupEnumValue())
			.setEnabled(lookupDetail.getEnabled());
	}
	
	
	public static LookupDetail mapLookupDetail(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto,LookupDetail ld) {
		return lookupDetail
			.setId(lookupDetailDto.getId())
			.setName(lookupDetailDto.getName())
			.setDescription(lookupDetailDto.getDescription())
			.setParentLookupDetail(ld)
			.setSerialNo(lookupDetailDto.getSerialNo())
			.setLookupEnumKey(lookupDetailDto.getLookupEnumKey())
		    .setLookupEnumValue(lookupDetailDto.getLookupEnumKey().getValue());
	}
	
	
	public static LookupDetailByLookupEnumResponse<LookupDetailDto> mapToLookupDetailByLookupEnumResponse(
    LookupEnum key, List<LookupDetail> lookupDetailList) {
		
		LookupDetailByLookupEnumResponse<LookupDetailDto> lookupDetailByLookupEnumResponse
			= new LookupDetailByLookupEnumResponse<LookupDetailDto>();
		
		lookupDetailByLookupEnumResponse.setKey(key);
		
		lookupDetailByLookupEnumResponse.setList(
			lookupDetailList.stream()
				.filter(l -> l.getLookupEnumKey().equals(key))
				.map(l -> mapLookupDetailDto(l, new LookupDetailDto()))
        //.sorted(Comparator.comparing(LookupDetailDto::getSerialNo))
				.collect(Collectors.toList()));
		
		return lookupDetailByLookupEnumResponse;
	}
}
