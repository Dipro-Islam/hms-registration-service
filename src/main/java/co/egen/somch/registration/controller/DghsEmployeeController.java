package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.service.DghsEmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/dghs-employee", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class DghsEmployeeController {

  private final DghsEmployeeService dghsEmployeeService;
  private final ApiResponseEntityFactory responseFactory;

  @GetMapping("/id")
  public ResponseEntity<ApiResponse<EmployeeDto>> getDghsEmployeeById(@RequestParam("id") String id) {
    return responseFactory.getResponse(dghsEmployeeService.getDghsEmployeeById(id));
  }

  @GetMapping("/search")
  public ResponseEntity<ApiResponse<List<EmployeeDto>>> searchDghsEmployee(@RequestParam Map<String,String> allParams) {
    return responseFactory.getResponse(dghsEmployeeService.getDghsEmployeeList(allParams));
  }

  @PostMapping("/update-all")
  public ResponseEntity<ApiResponse<String>> updateAll() {
    dghsEmployeeService.updateAll();
    return responseFactory.getResponse("Employee Information Updated Successfully.");
  }

  @PostMapping("/update-single-employee-info")
  public ResponseEntity<ApiResponse<EmployeeDto>> updateDghsSingleEmployeeInfo(@RequestBody EmployeeSearchDto searchDto) {
    return responseFactory.getResponse(dghsEmployeeService.updateDghsSingleEmployeeInfo(searchDto));
  }

}
