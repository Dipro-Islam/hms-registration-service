package com.egen.hsms.common.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.entity.Person;
import com.egen.hsms.common.entity.QLookup;
import com.egen.hsms.common.entity.QPerson;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.utill.common.ObjectUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.mapper.SimpleConverter;
import com.egen.hsms.common.repository.LookupRepository;

import javax.persistence.EntityManager;

@Service
public class LookupService {

    private final EntityManager entityManager;
    private final LookupRepository lookupRepository;
    private final SimpleConverter commonMapper;

    @Autowired
    public LookupService(EntityManager entityManager,
                         LookupRepository lookupRepository,
                         SimpleConverter commonMapper) {
        this.entityManager = entityManager;
        this.lookupRepository = lookupRepository;
        this.commonMapper = commonMapper;
    }

    public void saveLookup(LookupDto lookupDto) {
        Lookup lookup = new ModelMapper().map(lookupDto, Lookup.class);
        lookup.setStatus(1);
        lookupRepository.save(lookup);
    }

    public LookupDto getLookupById(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup not found with id %s", id));
        }
        return lookupOptional.map(lookup -> new ModelMapper().map(lookup, LookupDto.class))
                .orElse(new LookupDto());
    }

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

    public Page<Lookup> getAllActiveLookup(String searchTerm, int page, int size) {

        final QLookup lookup = QLookup.lookup;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(lookup.lookupUid.containsIgnoreCase(searchTerm));
            whereCondition.or(lookup.lookupName.containsIgnoreCase(searchTerm));
            whereCondition.or(lookup.lookupDescription.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Lookup> query = new JPAQuery<>(entityManager);
        query.from(lookup)
                .orderBy(lookup.id.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }
}
