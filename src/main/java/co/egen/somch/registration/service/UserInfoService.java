package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.UserInfoDto;
import co.egen.somch.registration.entity.UserInfo;
import co.egen.somch.registration.repository.UserInfoRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.UserInfoTransformService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserInfoService {

	private final UserInfoRepository userInfoRepository;
	private final EntityManager entityManager;
	private final EntityValidationService entityValidationService;
	
	public UserInfoDto saveUserInfo(UserInfoDto userInfoDto) {
		UserInfo userInfo= UserInfoTransformService.mapUserInfo(new UserInfo(), userInfoDto);
		UserInfo userInfoT= userInfoRepository.save(userInfo);
		return UserInfoTransformService.mapUserInfoDto(userInfoT, new UserInfoDto());
	}
	
}
