package com.egen.hsms.registration.service;

import com.egen.hsms.registration.entity.Lookup;
import com.egen.hsms.registration.repository.LookupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LookupService {

    private final LookupRepository lookupRepository;

    @Autowired
    public LookupService(LookupRepository lookupRepository) {
        this.lookupRepository = lookupRepository;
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
}
