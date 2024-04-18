package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeRoasterDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.service.EmployeeRoasterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employee-roaster", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoasterController {
  private final EmployeeRoasterService employeeRoasterService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<EmployeeRoasterDto>> save(@RequestBody List<EmployeeRoasterDto> employeeRoasterDtoList) {
    employeeRoasterService.save(employeeRoasterDtoList);
    return responseFactory.saveResponse("Employee roaster save successfully");
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<EmployeeRoasterDto>> update(@RequestBody EmployeeRoasterDto employeeRoasterDto) {
    employeeRoasterService.update(employeeRoasterDto);
    return responseFactory.saveResponse("Employee roaster update successfully");
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<EmployeeRoasterDto>>> search(@RequestBody EmployeeRoasterSearchDto searchDto) {
    return responseFactory.getResponse(employeeRoasterService.search(searchDto));
  }
}
