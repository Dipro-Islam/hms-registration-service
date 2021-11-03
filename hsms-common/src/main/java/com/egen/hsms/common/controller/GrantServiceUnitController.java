package com.egen.hsms.common.controller;

import java.util.List;
import java.util.Objects;
import javax.persistence.EntityManager;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.entity.GrantServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.proxy.AdminServiceProxyImpl;
import com.egen.hsms.common.service.GrantServiceUnitService;
import lombok.extern.slf4j.Slf4j;

@ApiSetupController
@Slf4j
public class GrantServiceUnitController {

    private final EntityManager entityManager;
    private final GrantServiceUnitService grantServiceUnitService;
    private final AdminServiceProxyImpl adminServiceProxyImpl;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public GrantServiceUnitController(EntityManager entityManager,
                                      GrantServiceUnitService grantServiceUnitService,
    								  AdminServiceProxyImpl adminServiceProxyImpl,
                                      ApiResponseEntityFactory responseFactory) {
        this.entityManager = entityManager;
        this.grantServiceUnitService = grantServiceUnitService;
        this.adminServiceProxyImpl = adminServiceProxyImpl;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/grant-service-unit")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> save(@Valid @RequestBody GrantServiceUnitDto grantServiceUnitDto) {

        try {
        	GrantServiceUnit grantServiceUnit = grantServiceUnitService.createGrantServiceUnit(grantServiceUnitDto);
            adminServiceProxyImpl.updateUserDepartmentAttribute(grantServiceUnit.getUser());
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/grant-service-unit/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            GrantServiceUnitDto grantServiceUnitDto = grantServiceUnitService.getGrantServiceUnitById(id);
            return responseFactory.getResponse(grantServiceUnitDto);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/grant-service-unit/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody GrantServiceUnitDto grantServiceUnitDto) {

        try {
        	GrantServiceUnit grantServiceUnit = grantServiceUnitService.updateServiceUnit(id, grantServiceUnitDto);
        	adminServiceProxyImpl.updateUserDepartmentAttribute(grantServiceUnit.getUser());
        	return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/grant-service-unit/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            grantServiceUnitService.changeGrantServiceUnitStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/grant-service-units")
    public ResponseEntity<?> getActiveList(@RequestParam(required = false) String searchTerm,
                                           @RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {

        try {

            if (Objects.nonNull(page)) {
                Page<GrantServiceUnit> grantServiceUnitList = grantServiceUnitService
                        .getAllGrantServiceUnit(searchTerm, page, size);
                return responseFactory.getResponse(grantServiceUnitList);
            } else {
                List<GrantServiceUnitDto> grantServiceUnitDtoList = grantServiceUnitService
                        .getAllGrantServiceUnit();
                return responseFactory.getResponse(grantServiceUnitDtoList);
            }

        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/grant-service-unit/user/{userId}")
    public ResponseEntity<?> getUserGrantedServiceUnitList(@PathVariable Long userId) {

        try {
            List<GrantServiceUnitDto> grantServiceUnitDtoList = grantServiceUnitService
                    .getAllServiceUnitByUserId(userId);
            return responseFactory.getResponse(grantServiceUnitDtoList);
        } catch (Exception e) {
            log.error("Error in getting user grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
