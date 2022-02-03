package co.egen.somch.registration.service;


import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.repository.LookupDetailRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.LookupDetailPredicateService;
import co.egen.somch.registration.service.transform.LookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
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
        LookupDetail lookupDetail = LookupDetailTransformService.mapLookupDetail(new LookupDetail(), lookupDetailDto);
        LookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
        return LookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new LookupDetailDto());
    }
    
    public LookupDetailDto update(String id, LookupDetailDto lookupDetailDto) {
        LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
        lookupDetail.setName(lookupDetailDto.getName());
        lookupDetail.setEnabled(lookupDetailDto.getEnabled());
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
    
    /*public Map<String, Object> getLookupDetailByUidList(List<String> uidList) {
        Map<String, Object> lookupMap = new HashMap<>();
        if (uidList.contains(ApiConstants.GENDER)) {
            lookupMap.put("genderList", getLookupDetailByUid(ApiConstants.GENDER));
        }
        if (uidList.contains(ApiConstants.ADVICE)) {
            lookupMap.put("adviceList", getLookupDetailByUid(ApiConstants.ADVICE));
        }
        return lookupMap;
    }*/
    
    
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
    
    public Page<LookupDetailDto> getAllLookupDetailPage() {
        List<LookupDetailDto> lookupDetailDtoList = lookupDetailRepository.findByEnabledTrue().stream()
            .map(d -> LookupDetailTransformService.mapLookupDetailDto(d, new LookupDetailDto()))
            .collect(Collectors.toList());
        return new PageImpl<>(lookupDetailDtoList);
    }
}
