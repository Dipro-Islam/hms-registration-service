package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.entity.ApiInfo;
import co.egen.somch.registration.entity.QApiInfo;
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

}
