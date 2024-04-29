package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.entity.LookupDetail;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LookupDetailTransformService {
	
	public static LookupDetailDto mapLookupDetailDto(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto){
		return lookupDetailDto
			.setId(lookupDetail.getId())
			.setName(lookupDetail.getName())
			.setDescription(lookupDetail.getDescription())
			/*.setParentLookupDetail(
        Objects.nonNull(lookupDetail.getParentLookupDetail()) ?
        LookupDetailTransformService.mapLookupDetailDto(lookupDetail.getParentLookupDetail(), new LookupDetailDto()) : null
      )*/
			.setParentId(lookupDetail.getParentId())
			.setSerialNo(lookupDetail.getSerialNo())
			.setLookupEnumKey(lookupDetail.getLookupEnumKey())
			.setLookupEnumValue(lookupDetail.getLookupEnumValue())
			.setStatusEnumKey(lookupDetail.getStatusEnumKey())
			.setStatusEnumValue(lookupDetail.getStatusEnumValue())
			.setEnabled(lookupDetail.getEnabled());
	}

	public static LookupDetail mapLookupDetail(LookupDetail lookupDetail, LookupDetailDto lookupDetailDto) {
		return lookupDetail
			.setId(lookupDetailDto.getId())
			.setName(lookupDetailDto.getName())
			.setDescription(lookupDetailDto.getDescription())
      /*.setParentLookupDetail(
        Objects.nonNull(lookupDetailDto.getParentLookupDetail()) ?
          LookupDetailTransformService.mapLookupDetail(new LookupDetail(), lookupDetailDto.getParentLookupDetail()) : null
      )*/
      .setParentId(lookupDetailDto.getParentId())
			.setSerialNo(lookupDetailDto.getSerialNo())
      .setLookupEnumKey(lookupDetailDto.getLookupEnumKey())
      .setLookupEnumValue(lookupDetailDto.getLookupEnumValue())
      .setStatusEnumKey(lookupDetailDto.getStatusEnumKey())
      .setStatusEnumValue(lookupDetailDto.getStatusEnumValue());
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
