package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.exception.UnknownException;
import co.egen.somch.registration.service.ApiTestService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.time.LocalDateTime;

@RestController
@RequestMapping
@Slf4j
//@AllArgsConstructor
public class ApiTestController {

  @Autowired
  private ApiResponseEntityFactory responseFactory;

  @Autowired
  private CurrentEmployeeProvider currentEmployeeProvider;

  @Value("${profilename}")
  private String profileName;

  @Autowired
  private ApiTestService apiTestService;

  @PostMapping("/test1")
  public ResponseEntity<ApiResponse<Page<DepartmentDto>>> test1() {
    return responseFactory.getResponse(this.apiTestService.test1());
  }


  @PostMapping("/test2")
  public ResponseEntity<ApiResponse<Page<DepartmentRoomDto>>> test2() {
    return responseFactory.getResponse(this.apiTestService.test2());
  }


  @PostMapping("/test-with-out-auth")
  public ResponseEntity<ApiResponse<String>> testWithoutAuth() {

    int mb = 1024 * 1024;
    MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
    long xmx = memoryBean.getHeapMemoryUsage().getMax() / mb;
    long xms = memoryBean.getHeapMemoryUsage().getInit() / mb;

    return responseFactory.getResponse(
      "test success with profile " + profileName + " with time " + LocalDateTime.now() +
        " Initial Memory (xms) in mb " + xms + " Max Memory (xmx) in mb " + xmx);
  }

  @PostMapping("/test-with-auth")
  public ResponseEntity<ApiResponse<String>> testWithAuth() {
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getId());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getFullName());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getUsername());
    return responseFactory.getResponse("test success");
  }

    /*@GetMapping("/test2/{id}")
    public ResponseEntity<ApiResponse<List<Object>>> test2(@PathVariable Integer v) {
        return responseFactory.getResponse(testService.getEmployeeDepartmentTest3(v));
    }*/


}
