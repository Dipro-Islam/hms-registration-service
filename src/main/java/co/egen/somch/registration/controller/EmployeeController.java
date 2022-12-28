package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeController extends BadRequestHandler {

    private final EmployeeService employeeService;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    public ResponseEntity<ApiResponse<EmployeeDto>> save(
      @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {

            return responseFactory.saveResponse("employee save success",
              employeeService.saveEmployee(employeeWithPasswordDto));

    }

    @PutMapping()
    public ResponseEntity<ApiResponse<EmployeeDto>> update(
      @RequestParam("id") String id,
      @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {
        try {
            return responseFactory.updateResponse("employee updated success",
              employeeService.updateEmployee(id, employeeWithPasswordDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.error("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @DeleteMapping()
    public ResponseEntity<ApiResponse<Object>> delete(
      @RequestParam("id") String id) {
        try {
            employeeService.disableEmployee(id);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee delete {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<EmployeeDto>> getById( @RequestParam("id") String id) {
        try {
            return responseFactory.getResponse(employeeService.getEmployeeById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting employee info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployee(
      @RequestBody EmployeeSearchDto employeeSearchDto) {
        try {
            if(Objects.nonNull(employeeSearchDto.getPage())) {
                return responseFactory.getResponse(employeeService.getAllEmployeePage(employeeSearchDto));
            } else {
                return responseFactory.getResponse(employeeService.getAllEmployeeList(employeeSearchDto));
            }
        } catch (Exception e) {
            log.error("Error in getting active Employee list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/employeeTypeList")
    public ResponseEntity<ApiResponse<List<EnumDto>>> getEmployeeTypeEnumList() {
        try {
            return responseFactory.getResponse(employeeService.getEmployeeTypeEnumList());
        } catch (Exception e) {
            log.error("Error in EmployeeTypeEnumList enum {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<EmployeeDto>> updateEmployeeProfile(
        @RequestParam("id") String id,
        @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {
        try {
            return responseFactory.updateResponse("employee profile updated successfully",
                employeeService.updateEmployeeProfile(id, employeeWithPasswordDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.error("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    /*@PostMapping("/setup/employee-profile-image")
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
