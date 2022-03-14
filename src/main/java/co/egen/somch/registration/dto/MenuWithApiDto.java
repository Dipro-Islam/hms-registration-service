package co.egen.somch.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class MenuWithApiDto {
	
	private String id;

	private String title;
	
	private String icon;
	
	private String data;
	
	private  List<String> apiDtoIdList;
	
	private List<ApiDto> apiDtoList;
	
}
