package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmergencyDTO;
import co.egen.somch.registration.dto.RegistrationDto;
import co.egen.somch.registration.dto.RegistrationSearchDto;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.service.PatientRegInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/patient-reg-info", produces = {"application/json"})
@Slf4j
public class PatientRegInfoController {

    private final PatientRegInfoService patientRegInfoService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PatientRegInfoController(
            PatientRegInfoService patientRegInfoService,
            ApiResponseEntityFactory responseFactory) {
        this.patientRegInfoService = patientRegInfoService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("")
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<Object> save(@Valid @RequestBody RegistrationDto registrationDto) {
        try {
            String uid = patientRegInfoService.saveRegistration(registrationDto);
            log.error("Success in save patient registration {}", uid);
            return responseFactory.saveResponse("patient registration successful with id " + uid);
        } catch (Exception e) {
            log.error("Error in save patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/{id}")
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(@PathVariable String id,
                                    @Valid @RequestBody RegistrationDto registrationDto) {
        try {
            patientRegInfoService.updateRegistration(id, registrationDto);
            return responseFactory.updateResponse("updated successfully", id);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in update patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/ticket-counter/{uid}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> ticketCounter(
            @PathVariable String uid,
            @Valid @RequestBody RegistrationDto registrationDto) {
        try {
            patientRegInfoService.updateRegistration(uid, registrationDto);
            byte[] exportedReport = patientRegInfoService.generateRegistrationSlip(uid);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", uid);
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            patientRegInfoService.changePatientStatusByUid(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getRegistration(@PathVariable("id") String id) {
        try {
            RegistrationDto registrationDto = patientRegInfoService.getRegistration(id);
            return responseFactory.getResponse(registrationDto);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> searchRegistration(@RequestParam(required = false) String regStartDate,
                                                @RequestParam(required = false) String regEndDate,
                                                @RequestParam(required = false) String regNo,
                                                @RequestParam(required = false) String phone,
                                                @RequestParam(required = false) String bloodGroup,
                                                @RequestParam(required = false) String departmentId,
                                                @RequestParam(required = false) String nid,
                                                @RequestParam(defaultValue = "0") Integer page,
                                                @RequestParam(defaultValue = "10") Integer size) {
        try {
            log.info("regStartDate: {}, regEndDate: {}, regNo: {}, phone: {}, bloodGroup: {}, departmentId: {}, nid: {} ",
                    regStartDate, regEndDate, regNo, phone, bloodGroup, departmentId, nid);

            Page<RegistrationDto> registrationDtoList = patientRegInfoService
                    .searchPatientRegistration(
                            regStartDate, regEndDate, regNo, phone, bloodGroup, departmentId, nid, page, size);
            return responseFactory.getResponse(registrationDtoList);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @PostMapping("/search-patient")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> search(@RequestBody RegistrationSearchDto searchDto) {
        try {
            log.info("RegistrationSearchDto: {}", searchDto);
            return responseFactory.getResponse(patientRegInfoService.searchPatientRegistrationList(searchDto));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/search/phone/{phone}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> searchRegistrationByPhone(@PathVariable("phone") String phone) {
        try {
            log.info("phone: {} ", phone);
            return responseFactory.getResponse(patientRegInfoService.searchPatientRegistrationByPhone(phone));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/search/mobile")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> searchRegistrationByMobile(@RequestParam("searchTerm") String searchTerm) {

        try {
            log.info("mobile: {} ", searchTerm);
            return responseFactory.getResponse(patientRegInfoService.searchPatientRegistrationByMobilOnly(searchTerm));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/search/{uid}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getRegistrationByUid(@PathVariable String uid) {
        try {
            log.info("Searching registration by uid: {} ", uid);
            return responseFactory.getResponse(patientRegInfoService.getRegistrationByPatientUid(uid));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/download-slip/{uid}")
    public ResponseEntity<?> getRegistrationSlip(@PathVariable String uid) {
        try {
            log.info("Searching registration by uid: {} ", uid);
            byte[] exportedReport = patientRegInfoService.generateRegistrationSlip(uid);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", uid);
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    /*@PostMapping("/profile-image")
    @PreAuthorize("hasRole('ROLE_FILE_UPLOAD')")
    public ResponseEntity<?> save(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(patientRegInfoService.patientProfileImageSave(file));
        } catch (Exception e) {
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/

   /* @GetMapping(value ="/profile-image",produces = "application/octet-stream")
    public ResponseEntity<?> patientProfileImageGet(@RequestParam String registrationId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.patientRegInfoService.getPatientProfileImage(registrationId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        } catch (Exception e){
            e.printStackTrace();
            return responseFactory.errorResponse("Error", e);
        }
    }*/

    @PostMapping("/emergency-registration")
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> emergencyRegistration(@RequestBody EmergencyDTO emergencyDTO) {
        try {
            PatientRegInfo patientRegInfo = patientRegInfoService.emergencyRegistration(emergencyDTO);
            return responseFactory.saveResponse(String.format("Emergency patient registration successfully with id {}", patientRegInfo.getId()));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in saving emergency registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/emergency-list")
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getAllEmergencyList() {
        try {
            return responseFactory.getResponse(patientRegInfoService.getAllEmergencyList());
        } catch (Exception ex) {
            log.error("Error in saving emergency registration {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PostMapping("/search-emergency-list") // parameter may more than one
    public ResponseEntity<?> searchingToEmergencyList() {
        return null;
    }


}
