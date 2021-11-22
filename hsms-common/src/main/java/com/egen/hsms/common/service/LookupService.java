package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.QLookup;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.utill.ObjectUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheNames = "lookupCache")
public class LookupService {

    private final EntityManager entityManager;
    private final LookupRepository lookupRepository;

    @Autowired
    public LookupService(EntityManager entityManager,
                         LookupRepository lookupRepository) {
        this.entityManager = entityManager;
        this.lookupRepository = lookupRepository;
    }

    @CacheEvict(cacheNames = "lookups", allEntries = true)
    public void saveLookup(LookupDto lookupDto) {
        Lookup lookup = new ModelMapper().map(lookupDto, Lookup.class);
        lookup.setStatus(1);
        lookupRepository.save(lookup);
    }

    @Cacheable(value = "lookups", key = "#id")
    public LookupDto getLookupById(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        return lookupOptional.map(lookup -> new ModelMapper().map(lookup, LookupDto.class))
                .orElse(new LookupDto());
    }

    @Caching(evict = {@CacheEvict(cacheNames = "lookups", allEntries = true)},
            put = {@CachePut(value = "lookups", key = "#id")})
    public void updateLookup(Long id, LookupDto lookupDto) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupName(lookupDto.getLookupName());
            lookupUpdate.setLookupUid(lookupDto.getLookupUid());
            lookupUpdate.setLookupDescription(ObjectUtils
                    .defaultIfNull(lookupDto.getLookupDescription()));
            lookupUpdate.setSqlWhereClause(ObjectUtils
                    .defaultIfNull(lookupDto.getSqlWhereClause()));
            lookupUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(lookupDto.getStatus(), 1));
            lookupRepository.save(lookupUpdate);
        });
    }


    public void deleteLookup(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupRepository.deleteById(id);
    }

    @Caching(evict = {@CacheEvict(cacheNames = "lookups", allEntries = true)},
            put = {@CachePut(value = "lookups", key = "#id")})
    public void changeLookupStatus(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupOptional.ifPresent(lookup -> {
            lookup.setStatus(0);
            lookupRepository.save(lookup);
        });

    }


    public List<LookupDto> findAllActiveLookup() {
        return lookupRepository.findAll()
                .stream().filter(lookup -> lookup.getStatus() == 1)
                .map(lookup -> new ModelMapper().map(lookup, LookupDto.class))
                .collect(Collectors.toList());
    }

    @Cacheable(cacheNames = "lookups")
    public List<Lookup> getAllActiveLookupCache(String searchTerm, int page, int size) {
        final QLookup lookup = QLookup.lookup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(lookup.lookupUid.containsIgnoreCase(searchTerm));
            whereCondition.or(lookup.lookupName.containsIgnoreCase(searchTerm));
            whereCondition.or(lookup.lookupDescription.containsIgnoreCase(searchTerm));
        }
        final JPAQuery<Lookup> query = new JPAQuery<>(entityManager);
        return query.from(lookup)
                .orderBy(lookup.id.asc())
                .where(whereCondition).fetch();
    }

    public Page<Lookup> getAllActiveLookup(String searchTerm, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        List<Lookup> lookupList = getAllActiveLookupCache(searchTerm, page, size);
        final int start = (int)pageable.getOffset();
        final int end = Math.min((start + pageable.getPageSize()), lookupList.size());
        return new PageImpl<>(lookupList.subList(start, end), pageable, lookupList.size()) ;
    }
}
