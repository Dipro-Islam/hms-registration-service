package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody EmployeeDto employeeDto) {
        try {
            return responseFactory.saveResponse("employee save success",
                employeeService.saveEmployee(employeeDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee save {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(@PathVariable("id") String id,
                                    @Valid @RequestBody EmployeeDto employeeDto) {
        try {
            return responseFactory.updateResponse("employee updated success",
                employeeService.updateEmployee(id, employeeDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            employeeService.disableEmployee(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeService.getEmployeeById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting employee info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getAllEmployee(@RequestParam(required = false) String searchTerm,
                                            @RequestParam(required = false) Integer page,
                                            @RequestParam(required = false) Integer size) {
        try {
            if(Objects.nonNull(page)) {
                return responseFactory.getResponse(employeeService.getAllEmployeePage(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(employeeService.getAllEmployeeList());
            }
        } catch (Exception e) {
            log.error("Error in getting active Employee list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


/*    @PostMapping("/search")
    //@PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getEmployee(
        @RequestParam String departmentId,
        @RequestParam String jobTitle,
        @RequestParam String jobType,
        @RequestParam String employeeType,
        @RequestParam(defaultValue = "0") Integer page,
        @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(employeeService.getAllActiveEmployee(
                departmentId, jobTitle, jobType, employeeType, page, size));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/


    /*@PostMapping("/setup/employee-profile-image")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeProfileImageSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(employeeService.employeeProfileImageSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
    
    /*@PostMapping("/setup/employee-signature")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeSignatureSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(employeeService.employeeSignatureSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
    
   /* @GetMapping(value ="/setup/employee-profile-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeProfileImageGet(@RequestParam String employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.employeeService.employeeProfileImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }*/
    
    /*@GetMapping(value ="/setup/employee-signature-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeSignatureImageGet(@RequestParam String employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.employeeService.employeeSignatureImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }*/
}
