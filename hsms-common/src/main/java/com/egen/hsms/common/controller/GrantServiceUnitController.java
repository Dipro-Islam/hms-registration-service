package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.GrantServiceUnitService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@ApiController
public class GrantServiceUnitController {


    private static final Logger logger = LoggerFactory.getLogger(GrantServiceUnitController.class);

    private final GrantServiceUnitService grantServiceUnitService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public GrantServiceUnitController(GrantServiceUnitService grantServiceUnitService,
                                      ApiResponseEntityFactory responseFactory) {
        this.grantServiceUnitService = grantServiceUnitService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/grant-service-unit")
    public ResponseEntity<?> save(@RequestBody GrantServiceUnitDto grantServiceUnitDto) {

        try {
            grantServiceUnitService.createGrantServiceUnit(grantServiceUnitDto);
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
