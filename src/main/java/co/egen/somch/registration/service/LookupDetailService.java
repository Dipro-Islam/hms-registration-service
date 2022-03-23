package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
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
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class LookupDetailService {

    private final EntityManager entityManager;
    private final LookupDetailRepository lookupDetailRepository;
    private final LookupEnumService lookupEnumService;
    private final EntityValidationService entityValidationService;

    public LookupDetailDto save(LookupDetailDto lookupDetailDto) {
        LookupDetail ld = null;
        if (lookupDetailDto.getParentId() != null) {
            ld = lookupDetailRepository.findById(lookupDetailDto.getParentId()).get();
        }
        LookupDetail lookupDetail = LookupDetailTransformService.mapLookupDetail(new LookupDetail(), lookupDetailDto, ld);
        LookupDetail savedLookupDetail = lookupDetailRepository.save(lookupDetail);
        return LookupDetailTransformService.mapLookupDetailDto(savedLookupDetail, new LookupDetailDto());
    }

    public LookupDetailDto update(String id, LookupDetailDto lookupDetailDto) {
        LookupDetail ld = null;
        if (lookupDetailDto.getParentId() != null) {
            ld = lookupDetailRepository.findById(lookupDetailDto.getParentId()).get();
        }
        LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
        lookupDetail .setName(lookupDetailDto.getName());
        lookupDetail .setDescription(lookupDetailDto.getDescription());
        lookupDetail .setParentLookupDetail(ld);
        lookupDetail.setSerialNo(lookupDetailDto.getSerialNo());
        lookupDetail.setLookupEnumKey(lookupDetailDto.getLookupEnumKey());
        lookupDetail.setLookupEnumValue(lookupDetailDto.getLookupEnumKey().getValue());
        return LookupDetailTransformService.mapLookupDetailDto(
                lookupDetailRepository.save(lookupDetail), new LookupDetailDto());
    }

    public void disable(String id) {
        LookupDetail lookupDetail = entityValidationService.validateLookupDetail(id);
        lookupDetail.setEnabled(false);
        lookupDetailRepository.save(lookupDetail);
    }

    public LookupDetailDto getLookupDetailById(String id) {
        return LookupDetailTransformService.mapLookupDetailDto(
                entityValidationService.validateLookupDetail(id), new LookupDetailDto());
    }


    public List<LookupDetailByLookupEnumResponse<LookupDetailDto>> getAllLookupDetailPageByEnumKeyList(LookupDetailSearchDto lookupDetailSearchDto) {

        List<LookupDetail> lookupDetailList = lookupDetailRepository.findByLookupEnumKeyIn(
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
                .map(l -> LookupDetailTransformService.mapLookupDetailDto(l, new LookupDetailDto()))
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
