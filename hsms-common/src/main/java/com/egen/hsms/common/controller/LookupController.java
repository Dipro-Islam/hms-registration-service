package com.egen.hsms.common.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupService;

@ApiController
public class LookupController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(LookupController.class);
	private final ApiResponseEntityFactory responseFactory;
	private final LookupService lookupService;

	@Autowired
	public LookupController(ApiResponseEntityFactory responseFactory
						, 	LookupService lookupService) {
		super();
		this.responseFactory = responseFactory;
		this.lookupService = lookupService;
	}
	
	@GetMapping("/setup/all")
	ResponseEntity<?> savePatientInformation(){
    	try {
	    	return responseFactory.getResponse(lookupService.findAll());
    	}catch (Exception e) {
    		LOGGER.error("Error in lookup setup {}",e.getMessage());
    		return responseFactory.errorResponse("Error", e);
    	}
    	
    }

}
