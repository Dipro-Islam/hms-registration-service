package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.exception.UnknownException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

  @PostMapping("/test-with-out-auth")
  public ResponseEntity<ApiResponse<String>> testWithoutAuth() {
    return responseFactory.getResponse("test success with profile " + profileName + " with time "
      + LocalDateTime.now());
  }

  @PostMapping("/test-with-auth")
  public ResponseEntity<ApiResponse<String>> testWithAuth() {
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getId());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getFullName());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getUsername());
    return responseFactory.getResponse("test success");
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
