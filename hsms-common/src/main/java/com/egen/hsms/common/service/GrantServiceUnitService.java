package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.entity.GrantServiceUnit;
import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.GrantServiceUnitRepository;
import com.egen.hsms.common.repository.ServiceUnitRepository;
import com.egen.hsms.common.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GrantServiceUnitService {

    private final UserRepository userRepository;
    private final ServiceUnitRepository serviceUnitRepository;
    private final GrantServiceUnitRepository grantServiceUnitRepository;

    @Autowired
    public GrantServiceUnitService(UserRepository userRepository,
                                   ServiceUnitRepository serviceUnitRepository,
                                   GrantServiceUnitRepository grantServiceUnitRepository) {
        this.userRepository = userRepository;
        this.serviceUnitRepository = serviceUnitRepository;
        this.grantServiceUnitRepository = grantServiceUnitRepository;
    }


    public void createGrantServiceUnit(GrantServiceUnitDto grantServiceUnitDto) {

        GrantServiceUnit grantServiceUnit = new ModelMapper().map(grantServiceUnitDto, GrantServiceUnit.class);

        if (grantServiceUnitDto.getUserId() != null) {
            Long userId = grantServiceUnitDto.getUserId();
            userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("User not found with id [%s]", userId)));
        }

        if (grantServiceUnitDto.getServiceUnitId() != null) {
            Long serviceUnitId = grantServiceUnit.getServiceUnitId();
            Optional<ServiceUnit> serviceUnitOptional = serviceUnitRepository.findById(serviceUnitId);
            if (!serviceUnitOptional.isPresent()) {
               throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", serviceUnitId));
            }
            grantServiceUnit.setServiceUnitName(serviceUnitOptional.get().getSuName());
        }

        grantServiceUnitRepository.save(grantServiceUnit);
    }
}
