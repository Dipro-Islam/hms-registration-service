package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.exception.UnknownException;
import co.egen.somch.registration.service.TestService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@Slf4j
@AllArgsConstructor
public class TestController {
    
    private final ApiResponseEntityFactory responseFactory;
    private final TestService testService;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    @PostMapping("/test-with-out-auth")
    public ResponseEntity<ApiResponse<String>> testWithoutAuth() {
        try {
            return responseFactory.getResponse("test success");
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/test-with-auth")
    public ResponseEntity<ApiResponse<String>> testWithAuth() {
        try {
            System.out.println(currentEmployeeProvider.getCurrentEmployee().getId());
            System.out.println(currentEmployeeProvider.getCurrentEmployee().getFullName());
            System.out.println(currentEmployeeProvider.getCurrentEmployee().getUsername());
            return responseFactory.getResponse("test success");
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/test1")
    public ResponseEntity<ApiResponse<String>> test1() {

        return responseFactory.getResponse("success test1");
    }

    @PostMapping("/test2")
    public ResponseEntity<ApiResponse<String>> test2() {

        throw new UnknownException();
        //return responseFactory.getResponse("success");
    }

    /*@GetMapping("/test2/{id}")
    public ResponseEntity<ApiResponse<List<Object>>> test2(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getEmployeeDepartmentTest3(v));
    }*/


}
