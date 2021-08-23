package com.egen.hsms.common.controller;

import com.egen.hsms.common.entity.ServiceUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupService;
import com.egen.hsms.common.service.ServiceUnitService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@ApiController
public class ServiceUnitController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceUnitController.class);
    private final ApiResponseEntityFactory responseFactory;
    private final ServiceUnitService serviceUnitService;

    @Autowired
    public ServiceUnitController(ApiResponseEntityFactory responseFactory,
                                 ServiceUnitService serviceUnitService) {
        this.responseFactory = responseFactory;
        this.serviceUnitService = serviceUnitService;
    }

    @PostMapping("/service-unit")
    public ResponseEntity<?> save(@RequestBody ServiceUnit serviceUnit) {

        try {
            serviceUnitService.createNewServiceUnit(serviceUnit);
            return responseFactory.saveResponse("service unit save success");
        } catch (Exception e) {
            LOGGER.error("Error in service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/service-unit/all")
    public ResponseEntity<?> savePatientInformation() {

        try {
            return responseFactory.getResponse(serviceUnitService.findAll());
        } catch (Exception e) {
            LOGGER.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

}
