package com.egen.hsms.registration.controller;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.dto.RegistrationSearchDto;
import com.egen.hsms.registration.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/v1/registration/patient-registration", produces = {"application/json"})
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
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> save(
            @Valid @RequestBody RegistrationDto registrationDto) {
        try {
            String uid = registrationService.saveRegistration(registrationDto);
            return responseFactory.saveResponse(uid);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/uid/{uid}")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> update(@PathVariable String uid,
                                    @Valid @RequestBody RegistrationDto registrationDto) {

        try {
            registrationService.updateRegistration(uid, registrationDto);
            return responseFactory.updateResponse(uid);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/ticket-counter/{uid}")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> ticketCounter(@PathVariable String uid,
                                           @Valid @RequestBody RegistrationDto registrationDto) {

        try {
            registrationService.updateRegistration(uid, registrationDto);

            byte[] exportedReport = registrationService.generateRegistrationSlip(uid);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", uid);
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            registrationService.changePatientStatusByUid(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> getRegistration(@PathVariable("id") Long id) {

        try {
            RegistrationDto registrationDto = registrationService.getRegistration(id);
            return responseFactory.getResponse(registrationDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> searchRegistration(@RequestParam(required = false) String regStartDate,
                                                @RequestParam(required = false) String regEndDate,
                                                @RequestParam(required = false) String regNo,
                                                @RequestParam(required = false) String phone,
                                                @RequestParam(required = false) String bloodGroup,
                                                @RequestParam(required = false) Long departmentId,
                                                @RequestParam(required = false) String nid,
                                                @RequestParam(defaultValue = "0") Integer page,
                                                @RequestParam(defaultValue = "10") Integer size) {

        try {
            logger.info("regStartDate: {}, regEndDate: {}, regNo: {}, phone: {}, bloodGroup: {}, departmentId: {}, nid: {} ",
                    regStartDate, regEndDate, regNo, phone, bloodGroup, departmentId, nid);

            Page<RegistrationDto> registrationDtoList = registrationService
                    .searchPatientRegistration(regStartDate, regEndDate,
                            regNo, phone, bloodGroup, departmentId, nid, page, size);

            return responseFactory.getResponse(registrationDtoList);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PostMapping("/search-patient")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> search(@RequestBody RegistrationSearchDto searchDto) {

        try {
            logger.info("RegistrationSearchDto: {}", searchDto);

            Page<RegistrationDto> registrationDtoList = registrationService
                    .searchPatientRegistrationList(searchDto);

            return responseFactory.getResponse(registrationDtoList);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/search/phone/{phone}")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> searchRegistrationByPhone(@PathVariable("phone") String phone) {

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


    @GetMapping("/search/mobile")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> searchRegistrationByMobile(@RequestParam("searchTerm") String searchTerm) {

        try {
            logger.info("mobile: {} ", searchTerm);
            return responseFactory.getResponse(registrationService
                    .searchPatientRegistrationByMobilOnly(searchTerm));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/search/{uid}")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> getRegistrationByUid(@PathVariable String uid) {
        try {
            logger.info("Searching registration by uid: {} ", uid);
            return responseFactory.getResponse(registrationService
                    .getRegistrationByPatientUid(uid));
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/download-slip/{uid}")
    public ResponseEntity<?> getRegistrationSlip(@PathVariable String uid) {
        try {
            logger.info("Searching registration by uid: {} ", uid);

            byte[] exportedReport = registrationService.generateRegistrationSlip(uid);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", uid);
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);

        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PostMapping("/profile-image")
    @PreAuthorize("hasRole('ROLE_FILE_UPLOAD')")
    public ResponseEntity<?> save(
            @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(registrationService.patientProfileImageSave(file));
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping(value ="/profile-image",produces = "application/octet-stream")
    public ResponseEntity<?> patientProfileImageGet(@RequestParam Long registrationId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.registrationService.getPatientProfileImage(registrationId);
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(file.length)
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(file);
        } catch (Exception e){
            e.printStackTrace();
            return responseFactory.errorResponse("Error", e);
        }
    }


}
