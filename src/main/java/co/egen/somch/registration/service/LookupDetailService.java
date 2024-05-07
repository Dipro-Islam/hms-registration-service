package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.LookupDetailRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.LookupDetailPredicateService;
import co.egen.somch.registration.service.transform.LookupDetailTransformService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.springframework.data.redis.core.RedisTemplate;

@Service
@Slf4j
@AllArgsConstructor
public class LookupDetailService {

  private final EntityManager entityManager;
  private final LookupDetailRepository lookupDetailRepository;
  private final EntityValidationService entityValidationService;
  private final RedisTemplate<String, String> redisTemplate;

  @org.springframework.transaction.annotation.Transactional
  public LookupDetailDto save(LookupDetailDto lookupDetailDto) {
    final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
    final JPAQuery<LookupDetail> query = new JPAQuery<>(entityManager);
    LookupDetail existingLookupDetail = query.from(qLookupDetail)
      .where(qLookupDetail.name.equalsIgnoreCase(lookupDetailDto.getName()))
      .fetchFirst();
    if (ObjectUtils.isEmpty(existingLookupDetail)) {
      LookupDetail lookupDetail = LookupDetailTransformService.mapLookupDetail(new LookupDetail(), lookupDetailDto);
      LookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
      return LookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new LookupDetailDto());
    } else {
      throw new UserInformException(String.format("Lookup name already exist!"));
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public LookupDetailDto update(String id, LookupDetailDto lookupDetailDto) {
    LookupDetail ld = null;
    if (lookupDetailDto.getParentId() != null) {
      ld = lookupDetailRepository.findById(lookupDetailDto.getParentId()).get();
    }
    LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
    lookupDetail.setName(lookupDetailDto.getName());
    lookupDetail.setDescription(lookupDetailDto.getDescription());
    lookupDetail.setParentLookupDetail(ld);
    lookupDetail.setSerialNo(lookupDetailDto.getSerialNo());
    lookupDetail.setLookupEnumKey(lookupDetailDto.getLookupEnumKey());
    lookupDetail.setLookupEnumValue(lookupDetailDto.getLookupEnumKey().getValue());
    lookupDetail.setEnabled(Objects.requireNonNullElse(lookupDetailDto.getEnabled(), Boolean.TRUE));
    return LookupDetailTransformService.mapLookupDetailDto(
      lookupDetailRepository.save(lookupDetail), new LookupDetailDto());
  }

  @org.springframework.transaction.annotation.Transactional
  public void disable(String id) {
    LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
    lookupDetail.setEnabled(false);
    lookupDetailRepository.save(lookupDetail);
  }

  public LookupDetailDto getLookupDetailById(String id) {

    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    if(Boolean.TRUE.equals(redisTemplate.hasKey("lookupDetail3"))) {
      System.out.println(valueOps.get("lookupDetail3"));
      return new LookupDetailDto();
    }

    return LookupDetailTransformService.mapLookupDetailDto(
      entityValidationService.validateLookupDetail(id), new LookupDetailDto());
  }

  public List<LookupDetailByLookupEnumResponse<LookupDetailDto>> getAllLookupDetailPageByEnumKeyList(
    LookupDetailSearchDto lookupDetailSearchDto) {
    final QLookupDetail ld = QLookupDetail.lookupDetail;
    final QLookupDetail ldp = new QLookupDetail("ldp");
    final JPAQuery<LookupDetail> query = new JPAQuery<>(entityManager);
    /*BooleanBuilder bb = new BooleanBuilder();
    if (!CollectionUtils.isEmpty(lookupDetailSearchDto.getLookupEnumKeyList())) {
      bb.and(ld.id.in(lookupDetailSearchDto.getSearchTerm()));
    }*/
    List<LookupDetail> lookupDetailList = query.from(ld)
      .leftJoin(ld.parentLookupDetail, ldp)
      .where(
        ld.enabled.eq(true)
          .and(ld.lookupEnumKey.in(lookupDetailSearchDto.getLookupEnumKeyList()))
      )
      .fetch();

    if(isRedisConnectionAvailable() && Boolean.TRUE.equals(redisTemplate.hasKey("lookupDetail4"))) {
      ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
      System.out.println("lookupDetail4");
      System.out.println(valueOps.get("lookupDetail4"));
      return List.of();
    }

    List<LookupDetailByLookupEnumResponse<LookupDetailDto>> list = lookupDetailSearchDto.getLookupEnumKeyList()
      .stream()
      .map(key -> LookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(key, lookupDetailList))
      .collect(Collectors.toList());
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      if(isRedisConnectionAvailable()) {
        valueOps.set("lookupDetail4", new ObjectMapper().writeValueAsString(list), 30, TimeUnit.SECONDS);
      }
    } catch (Exception e) {
      throw new UserInformException("");
    }

    return list;
  }

  public Page<LookupDetailDto> searchLookupDetail(LookupDetailSearchDto lookupDetailSearchDto) {
    Predicate predicate = LookupDetailPredicateService.lookupDetailSearch(lookupDetailSearchDto);
    Pageable pageable = PageRequest.of(lookupDetailSearchDto.getPage(), lookupDetailSearchDto.getSize(),
      Sort.by("createdDate").descending());
    var resultPageList = lookupDetailRepository.findAll(predicate, pageable);
    var resultList = resultPageList.getContent().stream()
      .map(l -> LookupDetailTransformService.mapLookupDetailDto(l, new LookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
  }

  public Page<LookupDetailDto> getAllLookupDetail(LookupDetailSearchDto lookupDetailSearchDto) {
    List<LookupDetailDto> lookupDetailDtoList = lookupDetailRepository.findByEnabledTrue().stream()
      .filter(o -> Objects.requireNonNullElse(o.getEnabled(), true))
      .map(l -> LookupDetailTransformService.mapLookupDetailDto(l, new LookupDetailDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(lookupDetailDtoList);
  }

  public String getLookupDetailDtoListAsString(List<LookupDetailDto> lookupDetailDtoList) {
    ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
    try {
      var itemList = new ArrayList<String>();
      for (var product : lookupDetailDtoList) {
        itemList.add(ow.writeValueAsString(product));
      }
      return itemList.stream().collect(Collectors.joining(",", "[", "]"));
    } catch (JsonProcessingException e) {
      log.error("Error in LookupDetailDto conversion !!!");
      throw new RuntimeException(e.getMessage());
    }
  }

  public List<LookupDetailDto> getLookupDetailDtoListFromString(String detailString) {
    try {
      return Arrays.asList(new ObjectMapper().readValue(detailString, LookupDetailDto[].class));
    } catch (JsonProcessingException e) {
      log.error("Error in LookupDetailDto dto conversion from string !!!");
      throw new RuntimeException(e.getMessage());
    }
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get("lookupDetail3");
      return true;
    } catch (Exception e) {
      return false;
    }
  }

}
