package co.egen.somch.registration.service;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiConstants;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.proxy.AuthorizationServiceProxy;
import co.egen.somch.registration.repository.LookupDetailRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;

@Service
@Slf4j
public class LookupDetailService {
    
    private final EntityManager entityManager;
    private final LookupDetailRepository lookupDetailRepository;
    private final LookupEnumService lookupEnumService;
    private final AuthorizationServiceProxy authorizationServiceProxy;
    
    @Autowired
    public LookupDetailService(EntityManager entityManager,
                               LookupDetailRepository lookupDetailRepository,
                               LookupEnumService lookupEnumService,
                               AuthorizationServiceProxy authorizationServiceProxy) {
        this.entityManager = entityManager;
        this.lookupDetailRepository = lookupDetailRepository;
        this.lookupEnumService = lookupEnumService;
        this.authorizationServiceProxy = authorizationServiceProxy;
    }
    
    public void saveLookupDetail(LookupDetailDto lookupDetailDto) {
        LookupDetail lookupDetail = new ModelMapper().map(lookupDetailDto, LookupDetail.class);
        /*Long lookupId = lookupDetailDto.getLookupId();
        lookupDetail.setLookup(lookupRepository.findById(lookupId)
                                   .orElseThrow(() -> new NotFoundException(String.format("Lookup not found with id [%s]", lookupId))));
        lookupDetail.setLookupDetailUid(UUID.randomUUID().toString());
        lookupDetail.setStatus(lookupDetailDto.getStatus());*/
        lookupDetailRepository.save(lookupDetail);
    }
    
    public void updateLookupDetail(String id, LookupDetailDto lookupDetailDto) {
        Optional<LookupDetail> lookupDetailOptional = lookupDetailRepository.findById(id);
        if (!lookupDetailOptional.isPresent()) {
            throw new NotFoundException(String.format("LookupDetail not found with id [%s]", id));
        }
        lookupDetailOptional.ifPresent(lookupUpdate -> {
            lookupUpdate.setName(Objects.nonNull(lookupDetailDto.getName()) ? lookupDetailDto.getName() : null);
            lookupUpdate.setStatus(ObjectUtils.requireNonNullElse(lookupDetailDto.getStatus(), 1));
            lookupDetailRepository.save(lookupUpdate);
        });
    }
    
    public void deleteLookupDetail(String id) {
        Optional<LookupDetail> lookupOptional = lookupDetailRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String.format("Lookup List not found with id %s", id));
        }
        lookupDetailRepository.deleteById(id);
    }
    
    public LookupDetailDto getLookupDetailById(String id) {
        /*return lookupDetailRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String.format("Lookup detail not found with id [%s]", id)));*/
        Optional<LookupDetail> lookupListOptional = lookupDetailRepository.findById(id);
        if (!lookupListOptional.isPresent()) {
            throw new NotFoundException(String.format("LookupDetail not found with id [%s]", id));
        }
        return lookupListOptional
            .map(lookupList -> new ModelMapper().map(lookupList, LookupDetailDto.class))
            .orElse(new LookupDetailDto());
    }
    
    public List<LookupDetail> getLookupDetail() {
        return lookupDetailRepository.findAll();
    }
    
    public List<LookupDetailDto> getAllActiveLookupDetail() {
       /* return lookupDetailRepository.findAllByStatus(1).stream()
            .map(lookupList -> new ModelMapper().map(lookupList, LookupDetailDto.class))
            .collect(Collectors.toList());*/
        return null;
    }

    /*public Page<LookupDetail> getActiveLookupDetail(String searchTerm, int page, int size) {
        final QLookupDetail lookupDetail = QLookupDetail.lookupDetail;
        BooleanBuilder whereCondition = new BooleanBuilder();
        final JPAQuery<LookupDetail> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(lookupDetail.lookupDetail.lookupListName.containsIgnoreCase(searchTerm));
            whereCondition.or(lookupDetail.lookupDetail.lookupListUid.containsIgnoreCase(searchTerm));
            whereCondition.or(lookupDetail.lookup.lookupUid.containsIgnoreCase(searchTerm));
            whereCondition.or(lookupDetail.lookup.lookupName.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        query.from(lookupDetail)
                .orderBy(lookupDetail.lookup.lookupName.asc(),lookupDetail.lookupDetail.lookupListName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }*/
    
    public List<LookupDetail> getLookupDetailByUid(String uid) {
        //return lookupDetailRepository.getListByUid(uid);
        return null;
    }
    
    public List<LookupDetail> getLookupDetailByParentId(Long parentId) {
        //return lookupDetailRepository.findAllByLookupListParentIdAndStatus(parentId, 1);
        return null;
    }
    
    public Map<String, Object> getLookupDetailByUidList(List<String> uidList) {
        Map<String, Object> lookupMap = new HashMap<>();
        if (uidList.contains(ApiConstants.GENDER)) {
            lookupMap.put("genderList", getLookupDetailByUid(ApiConstants.GENDER));
        }
        
        if (uidList.contains(ApiConstants.BLOOD_GROUP)) {
            lookupMap.put("bloodGroupList", getLookupDetailByUid(ApiConstants.BLOOD_GROUP));
        }
        
        if (uidList.contains(ApiConstants.MARITAL_STATUS)) {
            lookupMap.put("maritalStatusList", getLookupDetailByUid(ApiConstants.MARITAL_STATUS));
        }
        
        if (uidList.contains(ApiConstants.REG_TYPE)) {
            lookupMap.put("regTypeList", getLookupDetailByUid(ApiConstants.REG_TYPE));
        }
        
        if (uidList.contains(ApiConstants.DISTRICT)) {
            lookupMap.put("districtList", getLookupDetailByUid(ApiConstants.DISTRICT));
        }
        
        if (uidList.contains(ApiConstants.NATIONALITY)) {
            lookupMap.put("nationalityList", getLookupDetailByUid(ApiConstants.NATIONALITY));
        }
        
        if (uidList.contains(ApiConstants.RELIGION)) {
            lookupMap.put("religionList", getLookupDetailByUid(ApiConstants.RELIGION));
        }
        
        if (uidList.contains(ApiConstants.OCCUPATION)) {
            lookupMap.put("occupationList", getLookupDetailByUid(ApiConstants.OCCUPATION));
        }
        
        if (uidList.contains(ApiConstants.RELATIONSHIP)) {
            lookupMap.put("relationshipList", getLookupDetailByUid(ApiConstants.RELATIONSHIP));
        }
        
        if (uidList.contains(ApiConstants.DIVISION)) {
            lookupMap.put("divisionList", getLookupDetailByUid(ApiConstants.DIVISION));
        }
        
        if (uidList.contains(ApiConstants.FLOOR)) {
            lookupMap.put("floorList", getLookupDetailByUid(ApiConstants.FLOOR));
        }
        
        if (uidList.contains(ApiConstants.SALUTATION)) {
            lookupMap.put("salutationList", getLookupDetailByUid(ApiConstants.SALUTATION));
        }
        
        if (uidList.contains(ApiConstants.JOB_TYPE)) {
            lookupMap.put("jobTypeList", getLookupDetailByUid(ApiConstants.JOB_TYPE));
        }
        
        if (uidList.contains(ApiConstants.JOB_TITLE)) {
            lookupMap.put("jobTitleList", getLookupDetailByUid(ApiConstants.JOB_TITLE));
        }
        
        if (uidList.contains(ApiConstants.EMPLOYEE_TYPE)) {
            lookupMap.put("employeeTypeList", getLookupDetailByUid(ApiConstants.EMPLOYEE_TYPE));
        }
        
        if (uidList.contains(ApiConstants.HR_TYPE)) {
            lookupMap.put("hrTypeList", getLookupDetailByUid(ApiConstants.HR_TYPE));
        }
        
        if (uidList.contains(ApiConstants.CHIEF_COMPLAINT)) {
            lookupMap.put("chiefComplaintList", getLookupDetailByUid(ApiConstants.CHIEF_COMPLAINT));
        }
        
        if (uidList.contains(ApiConstants.ADVICE)) {
            lookupMap.put("adviceList", getLookupDetailByUid(ApiConstants.ADVICE));
        }
        return lookupMap;
    }
    
    
    public Object getLookupDetailPage(String searchTerm, Integer page, Integer size) {
        return null;
    }
    
    public Object getLookupDetailList() {
        return null;
    }
    
    public Object getLookupListByParentId(Long parentId) {
        return null;
    }
}
