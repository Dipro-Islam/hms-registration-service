package com.egen.hsms.common.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupService;
import com.egen.hsms.common.service.ServiceUnitService;

@ApiController
public class ServiceUnitController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ServiceUnitController.class);
	private final ApiResponseEntityFactory responseFactory;
	private final ServiceUnitService serviceUnitService;

	@Autowired
	public ServiceUnitController(ApiResponseEntityFactory responseFactory
						, 	ServiceUnitService serviceUnitService) {
		super();
		this.responseFactory = responseFactory;
		this.serviceUnitService = serviceUnitService;
	}
	
	@GetMapping("/service-unit/all")
	ResponseEntity<?> savePatientInformation(){
    	try {
	    	return responseFactory.getResponse(serviceUnitService.findAll());
    	}catch (Exception e) {
    		LOGGER.error("Error in lookup setup {}",e.getMessage());
    		return responseFactory.errorResponse("Error", e);
    	}
    	
    }

}
