package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.ApiInfoSearchByRoleApiInfoDto;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.entity.ApiInfo;
import co.egen.somch.registration.entity.QApiInfo;
import co.egen.somch.registration.entity.QRoleApiInfo;
import co.egen.somch.registration.entity.RoleApiInfo;
import co.egen.somch.registration.repository.ApiInfoRepository;
import co.egen.somch.registration.service.predicate.ApiInfoPredicateService;
import co.egen.somch.registration.service.transform.ApiInfoTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ApiInfoService {

  private final EntityManager entityManager;
  private final ApiInfoRepository apiInfoRepository;

  @org.springframework.transaction.annotation.Transactional
  public List<ApiInfoDto> saveList(List<ApiInfoDto> apiInfoDtoList) {
    List<ApiInfo> apiInfoList = apiInfoDtoList.stream()
      .map(ApiInfoTransformService::toApiInfo)
      .collect(Collectors.toList());
    List<ApiInfo> apiInfoListFromDb = this.apiInfoRepository.saveAll(apiInfoList);
    return apiInfoListFromDb.stream()
      .map(ApiInfoTransformService::toApiInfoDto)
      .collect(Collectors.toList());
  }

  public Page<ApiInfoDto> searchApiInfo(ApiInfoSearchDto apiInfoSearchDto) {
    final QApiInfo qApiInfo = QApiInfo.apiInfo;
    final JPAQuery<ApiInfo> query = new JPAQuery<>(entityManager);
    Predicate predicate = ApiInfoPredicateService.apiInfoSearch(apiInfoSearchDto);
    Pageable pageable = PageRequest.of(apiInfoSearchDto.getPage(), apiInfoSearchDto.getSize());
    var apiInfoList = query.from(qApiInfo)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<ApiInfoDto> apiInfoDtoList = apiInfoList.stream()
      .map(ApiInfoTransformService::toApiInfoDto)
      .collect(Collectors.toList());
    return new PageImpl<>(apiInfoDtoList, pageable, query.fetchCount());
  }

  public Page<ApiInfoDto> searchApiInfoByRoleApiInfo(ApiInfoSearchByRoleApiInfoDto apiInfoSearchByRoleApiInfoDto) {
    final QApiInfo qApiInfo = QApiInfo.apiInfo;
    final QRoleApiInfo qRoleApiInfo = QRoleApiInfo.roleApiInfo;
    final JPAQuery<RoleApiInfo> query = new JPAQuery<>(entityManager);
    Predicate predicate = ApiInfoPredicateService.apiInfoSearchByRoleApiInfo(apiInfoSearchByRoleApiInfoDto);
    Pageable pageable = PageRequest.of(apiInfoSearchByRoleApiInfoDto.getPage(), apiInfoSearchByRoleApiInfoDto.getSize());
    var roleApiInfoList = query.from(qRoleApiInfo)
      .leftJoin(qRoleApiInfo.apiInfo, qApiInfo).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    var apiInfoList = roleApiInfoList.parallelStream().map(e -> e.getApiInfo()).collect(Collectors.toList());
    List<ApiInfoDto> apiInfoDtoList = apiInfoList.stream()
      .map(ApiInfoTransformService::toApiInfoDto)
      .collect(Collectors.toList());
    return new PageImpl<>(apiInfoDtoList, pageable, query.fetchCount());
  }


}
