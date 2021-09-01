package com.egen.hsms.registration.controller;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.registration.dto.RegistrationDto;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.service.RegistrationService;

import java.util.List;


@RestController
@RequestMapping(path = "/v1/registration", produces = {"application/json"})
public class RegistrationController {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

    private final RegistrationService registrationService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public RegistrationController(RegistrationService registrationService,
                                  ApiResponseEntityFactory responseFactory) {
        this.registrationService = registrationService;
        this.responseFactory = responseFactory;
    }


    @PostMapping()
    public ResponseEntity<?> saveRegistration(@RequestBody RegistrationDto registrationDto) {

        try {
        	//@TODO add generic validation to shofiq

            String uid = registrationService.saveRegistration(registrationDto);
            return responseFactory.saveResponse(uid);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getRegistration(@PathVariable("id") Long id) {

        try {
            RegistrationDto registrationDto = registrationService.getRegistration(id);
            //@TODO custom converter to return RegistrationDto
            return responseFactory.getResponse(registrationDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/uid/{uid}")
    public ResponseEntity<?> getRegistrationByUid(@PathVariable("uid") String uid) {

        try {
            RegistrationDto registrationDto = new ModelMapper()
                    .map(registrationService.getRegistrationByPatientUid(uid), RegistrationDto.class);
            //@TODO custom converter to return RegistrationDto
            return responseFactory.getResponse(registrationDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/uid/{uid}")
    public ResponseEntity<?> updateRegistration(@PathVariable String uid,
                                                @RequestBody RegistrationDto registrationDto) {

        try {
        	//@TODO add generic validation to shofiq
            registrationService.updatePatient(uid, registrationDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/uid/{uid}")
    public ResponseEntity<?> deletePatient(@PathVariable("uid") String uid) {
        try {
        	//@TODO we will not delete entity we only make status false
            registrationService.changePatientStatusByUid(uid);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/search")
    public ResponseEntity<?> searchRegistration(@RequestParam(required = false) String regStartDate,
                                                @RequestParam(required = false) String regEndDate,
                                                @RequestParam(required = false) String regNo,
                                                @RequestParam(required = false) String phone,
                                                @RequestParam(required = false) String bloodGroup,
                                                @RequestParam(required = false) String nid,
                                                @RequestParam(defaultValue = "1") int page,
                                                @RequestParam(defaultValue = "10") int size) {
        try {
            logger.info("regStartDate: {}, regEndDate: {}, regNo: {}, phone: {}, bloodGroup: {}, nid: {} ",
                    regStartDate, regEndDate, regNo, phone, bloodGroup, nid);
          //@TODO return dto instead of entity

            List<RegistrationDto> registrationDtoList = registrationService
                    .searchPatientRegistration(regStartDate, regEndDate,
                            regNo, phone, bloodGroup, nid, page, size);

            return responseFactory.getResponse(registrationDtoList);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/search/phone/{phone}")
    public ResponseEntity<?> searchRegistrationByPhone(@PathVariable ("phone") String phone) {

        try {
            logger.info("phone: {} ", phone);
            return responseFactory.getResponse(registrationService
                    .searchPatientRegistrationByPhone(phone));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


}
