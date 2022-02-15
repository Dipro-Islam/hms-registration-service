package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.PatientAccountDto;
import co.egen.somch.registration.dto.UserInfoDto;
import co.egen.somch.registration.entity.UserInfo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;

import java.util.List;


public class UserInfoTransformService {
	
	public static UserInfo mapUserInfo(UserInfo userInfo, UserInfoDto userInfoDto) {
		ModelMapper modelMapper= new ModelMapper();
		modelMapper.getConfiguration().setPreferNestedProperties(false);
		return modelMapper.map(userInfoDto, UserInfo.class);
		
		/*BeanUtils.copyProperties(userInfoDto, userInfo);
		return userInfo;*/
	}
	
	public static UserInfoDto mapUserInfoDto(UserInfo userInfo, UserInfoDto userInfoDto){
		ModelMapper modelMapper= new ModelMapper();
		modelMapper.getConfiguration().setPreferNestedProperties(false);
		return modelMapper.map(userInfo, UserInfoDto.class);
		
		/*BeanUtils.copyProperties(userInfo, userInfoDto);
		return userInfoDto;*/
	}

	/*public static void copyProperties(Object source, Object target, Class<?> editable)
		throws BeansException
		
	public static void copyProperties(Object source, Object target, String... ignoreProperties)
		throws BeansException*/
}
