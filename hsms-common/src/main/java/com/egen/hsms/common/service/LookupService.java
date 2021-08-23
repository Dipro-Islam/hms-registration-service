package com.egen.hsms.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.repository.LookupRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LookupService {

    private final LookupRepository lookupRepository;

    @Autowired
    public LookupService(LookupRepository lookupRepository) {
        this.lookupRepository = lookupRepository;
    }
    
    public List<Lookup> findAll() throws Exception{
    	return lookupRepository.findAll();
    }

    public void saveLookup(Lookup lookup) {
        lookup.setLookupUid(UUID.randomUUID().toString());
        lookupRepository.save(lookup);
    }

    public Lookup getLookupById(Long id) {
        return lookupRepository.findById(id)
                .orElse(new Lookup());
    }

    public void updateLookup(Long id, Lookup lookup) {

        lookupRepository.findById(id).ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupName(lookup.getLookupName());
            lookupUpdate.setLookupDescription(lookup.getLookupDescription());
            lookupUpdate.setSqlWhereClause(lookup.getSqlWhereClause());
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
