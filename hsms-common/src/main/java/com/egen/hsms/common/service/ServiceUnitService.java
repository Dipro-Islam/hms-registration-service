package com.egen.hsms.common.service;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.repository.ServiceUnitRepository;

@Service
@Transactional
public class ServiceUnitService {

    private static final Logger LOG = LoggerFactory.getLogger(ServiceUnitService.class);
    
    private final ServiceUnitRepository serviceUnitRepository;

    @Autowired
    public ServiceUnitService(ServiceUnitRepository serviceUnitRepository) {
		this.serviceUnitRepository = serviceUnitRepository;
	}


    public void createNewServiceUnit(ServiceUnit serviceUnit) {
        serviceUnit.setSuUid(UUID.randomUUID().toString());
        serviceUnitRepository.save(serviceUnit);
    }


    public List<ServiceUnit> findAll() {
        return serviceUnitRepository.findAll();
    }
}
