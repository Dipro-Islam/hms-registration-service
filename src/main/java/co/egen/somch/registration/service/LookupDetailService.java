package co.egen.somch.registration.service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.enums.LookupEnum;
import co.egen.somch.registration.repository.LookupDetailRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.LookupDetailPredicateService;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
import co.egen.somch.registration.service.transform.LookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class LookupDetailService {
    
    private final EntityManager entityManager;
    private final LookupDetailRepository lookupDetailRepository;
    private final LookupEnumService lookupEnumService;
    private final EntityValidationService entityValidationService;
    
    public LookupDetailDto save(LookupDetailDto lookupDetailDto) {
        LookupEnum.isValidKey(lookupDetailDto.getLookupDetailEnumKey());
        lookupDetailDto.setLookupDetailEnumValue(
            LookupEnum.getEnumByKey(lookupDetailDto.getLookupDetailEnumKey()).getValue());
        LookupDetail lookupDetail = LookupDetailTransformService.mapLookupDetail(new LookupDetail(), lookupDetailDto);
        LookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
        return LookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new LookupDetailDto());
    }
    
    public LookupDetailDto update(String id, LookupDetailDto lookupDetailDto) {
        LookupEnum.isValidKey(lookupDetailDto.getLookupDetailEnumKey());
        LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
        lookupDetail.setLookupDetailEnumValue(
            LookupEnum.getEnumByKey(lookupDetailDto.getLookupDetailEnumKey()).getValue());
        
        lookupDetail.setName(lookupDetailDto.getName());
        return LookupDetailTransformService.mapLookupDetailDto(
            lookupDetailRepository.save(lookupDetail),new LookupDetailDto());
    }
    
    public void disable(String id) {
        LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
        lookupDetail.setEnabled(false);
        lookupDetailRepository.save(lookupDetail);
    }
    
    public LookupDetailDto getLookupDetailById(String id) {
        return LookupDetailTransformService.mapLookupDetailDto(
            entityValidationService.validateLookupDetail(id),new LookupDetailDto());
    }
    

    public List<LookupDetailByLookupEnumResponse<LookupDetailDto>> getAllLookupDetailPageByEnumKeyList(LookupDetailSearchDto lookupDetailSearchDto) {
        
        List<LookupDetail> lookupDetailList =lookupDetailRepository.findByLookupDetailEnumKeyIn(
            lookupDetailSearchDto.getLookupEnumKeyList());
        
        return lookupDetailSearchDto.getLookupEnumKeyList()
            .stream()
            .map(key -> LookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(key, lookupDetailList))
            .collect(Collectors.toList());
        
    }
    
    public Page<LookupDetailDto> searchLookupDetail(LookupDetailSearchDto lookupDetailSearchDto) {
        Predicate predicate = LookupDetailPredicateService.lookupDetailSearch(lookupDetailSearchDto);
        Pageable pageable = PageRequest.of(lookupDetailSearchDto.getPage(), lookupDetailSearchDto.getSize(),
                                           Sort.by("name").ascending());
        var resultPageList = lookupDetailRepository.findAll(predicate, pageable);
        var resultList = resultPageList.getContent().stream()
            .map(l -> LookupDetailTransformService.mapLookupDetailDto(l, new LookupDetailDto()) )
            .collect(Collectors.toList());
        return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
    }
    
    public Page<LookupDetailDto> getAllLookupDetail(LookupDetailSearchDto lookupDetailSearchDto) {
        List<LookupDetailDto> lookupDetailDtoList = lookupDetailRepository.findByEnabledTrue().stream()
            .map(l -> LookupDetailTransformService.mapLookupDetailDto(l, new LookupDetailDto()))
            .collect(Collectors.toList());
        return new PageImpl<>(lookupDetailDtoList);
    }
    
    
}
