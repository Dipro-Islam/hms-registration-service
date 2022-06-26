package co.egen.somch.registration.service.common;

import co.egen.somch.common.dto.registration_service.ApiDto;
import co.egen.somch.common.dto.registration_service.MenuWithApiDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class MenuGeneratorService {
	
	private List<MenuWithApiDto> getMenuWithApiDtoList(){
		ObjectMapper mapper = new ObjectMapper();
		try {
			File file = ResourceUtils.getFile("classpath:/MenuWithApiDto.json");
			File file2 = ResourceUtils.getFile("classpath:/ApiDtoList.json");
			List<MenuWithApiDto> menuWithApiDtoList = mapper.readValue(file, new TypeReference<List<MenuWithApiDto>>(){});
			List<ApiDto> apiDtoList = mapper.readValue(file2, new TypeReference<List<ApiDto>>(){});
			for(MenuWithApiDto menuWithApiDto:menuWithApiDtoList){
				menuWithApiDto.setApiDtoList(getApiDtoList(menuWithApiDto.getApiDtoIdList(), apiDtoList));
			}
			return menuWithApiDtoList;
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			throw new RuntimeException("???");
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("???");
		}
		
	}
	
	private List<ApiDto> getApiDtoList(List<String> apiIdList, List<ApiDto> apiDtoList) {
		return apiDtoList.stream()
			.filter(e-> apiIdList.contains(e.getId()))
			.collect(Collectors.toList());
	}
}
