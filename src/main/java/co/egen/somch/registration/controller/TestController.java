package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.service.DepartmentService;
import co.egen.somch.registration.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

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
    
    @GetMapping("/test2/{v}")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> test2(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getDepartmentTest2(v));
    }
    
    @GetMapping("/test3/{v}")
    public ResponseEntity<ApiResponse<List<EmployeeDepartmentDto>>> test3(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getEmployeeDepartmentTest3(v));
    }
    
}
