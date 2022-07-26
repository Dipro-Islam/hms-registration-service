package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.TestService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@Slf4j
@AllArgsConstructor
public class TestController {
    
    private final ApiResponseEntityFactory responseFactory;
    private final TestService testService;
    
    @GetMapping("/test")
    public ResponseEntity<ApiResponse<String>> test() {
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
    
    /*@GetMapping("/test2/{v}")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> test2(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getDepartmentTest2(v));
    }*/
    
    @GetMapping("/test3/{v}")
    public ResponseEntity<ApiResponse<List<EmployeeDepartmentDto>>> test3(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getEmployeeDepartmentTest3(v));
    }
    
}
