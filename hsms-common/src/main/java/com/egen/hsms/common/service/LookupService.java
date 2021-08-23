package com.egen.hsms.common.service;

import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.mapper.SimpleConverter;
import com.egen.hsms.common.repository.LookupRepository;

@Service
public class LookupService {

    private final LookupRepository lookupRepository;
    private final SimpleConverter commonMapper;

    @Autowired
    public LookupService(LookupRepository lookupRepository ,
    					 SimpleConverter commonMapper) {
        this.lookupRepository = lookupRepository;
        this.commonMapper = commonMapper;
    }
    
    public Page<LookupDto> findAll() throws Exception{
    	
    	return lookupRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->commonMapper.convert(obj) );
    	
		
    }

    public void saveLookup(LookupDto lookupDto) {
        Lookup lookup = new ModelMapper().map(lookupDto, Lookup.class);
        lookup.setLookupUid(UUID.randomUUID().toString());
        lookupRepository.save(lookup);
    }

    public Lookup getLookupById(Long id) {
        return lookupRepository.findById(id)
                .orElse(new Lookup());
    }

    public void updateLookup(Long id, LookupDto lookupDto) {
        lookupRepository.findById(id).ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupName(lookupDto.getLookupName());
            lookupUpdate.setLookupDescription(lookupDto.getLookupDescription());
            lookupUpdate.setSqlWhereClause(lookupDto.getSqlWhereClause());
            lookupRepository.save(lookupUpdate);
        });
    }


    public void deleteLookup(Long id) {
        Optional<Lookup> lookupOptional = lookupRepository.findById(id);
        if(!lookupOptional.isPresent()) {
            throw new IllegalArgumentException(String
                    .format("Lookup not found with id %s", id));
        }
        lookupRepository.deleteById(id);
    }
}
