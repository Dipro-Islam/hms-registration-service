package com.egen.hsms.common.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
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

    public ServiceUnit getServiceUnitById(Long id) {
        return serviceUnitRepository.findById(id)
                .orElse(new ServiceUnit());
    }

    public void updateServiceUnit(Long id, ServiceUnit serviceUnit) {
        serviceUnitRepository.findById(id).ifPresent(suUpdate -> {
            suUpdate.setSuParentId(Optional.ofNullable(serviceUnit.getSuParentId()).orElse(null));
            suUpdate.setSuName(serviceUnit.getSuName());
            suUpdate.setReportHeader(Optional.ofNullable(serviceUnit.getReportHeader()).orElse(null));
            suUpdate.setSuHod(Optional.ofNullable(serviceUnit.getSuHod()).orElse(null));
            suUpdate.setClinicalSuInd(Optional.ofNullable(serviceUnit.getClinicalSuInd()).orElse(null));
            suUpdate.setMedStoreInd(Optional.ofNullable(serviceUnit.getMedStoreInd()).orElse(null));
            suUpdate.setRadiologyInd(Optional.ofNullable(serviceUnit.getRadiologyInd()).orElse(null));
            suUpdate.setPathologyInd(Optional.ofNullable(serviceUnit.getPathologyInd()).orElse(null));
            suUpdate.setIpdInd(Optional.ofNullable(serviceUnit.getIpdInd()).orElse(null));
            suUpdate.setOtInd(Optional.ofNullable(serviceUnit.getOtInd()).orElse(null));
            suUpdate.setDentalInd(Optional.ofNullable(serviceUnit.getDentalInd()).orElse(null));
            suUpdate.setEyeInd(Optional.ofNullable(serviceUnit.getEyeInd()).orElse(null));
            suUpdate.setInvStoreInd(Optional.ofNullable(serviceUnit.getInvStoreInd()).orElse(null));
            suUpdate.setDefaultInd(Optional.ofNullable(serviceUnit.getDefaultInd()).orElse(null));
            suUpdate.setCashPointInd(Optional.ofNullable(serviceUnit.getCashPointInd()).orElse(null));
            suUpdate.setStatus(Optional.ofNullable(serviceUnit.getStatus()).orElse(null));

            serviceUnitRepository.save(suUpdate);
        });
    }


    public void deleteServiceUnit(Long id) {
        Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(id);
        if (!serviceUnitOptional.isPresent()) {
            throw new IllegalArgumentException(String
                    .format("Service unit not found with id [%s]", id));
        }
        serviceUnitRepository.deleteById(id);
    }

    public List<ServiceUnit> findAll() {
        return serviceUnitRepository.findAll();
    }
}
