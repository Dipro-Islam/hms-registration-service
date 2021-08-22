package com.egen.hsms.common.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.repository.LookupRepository;

@Service
@Transactional
public class LookupService {

    private static final Logger LOG = LoggerFactory.getLogger(LookupService.class);
    
    private final LookupRepository lookupRepository;

    @Autowired
    public LookupService(LookupRepository lookupRepository) {
		super();
		this.lookupRepository = lookupRepository;
	}

	public List<Lookup> findAll() throws Exception{
            
         return lookupRepository.findAll();               
    }

}
