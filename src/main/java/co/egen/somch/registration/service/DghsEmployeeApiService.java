package co.egen.somch.registration.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.external_api.dghs_employee.DghsEmployee;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DghsEmployeeApiService {

  private final Environment env;

  public DghsEmployee getDghsEmployeeById(String id) {
    try {
      String url = String.format("%s/1.0/shr/providers/%s.json", env.getProperty("dghs.api.hrm"), id);
      return new RestTemplate().exchange(url, HttpMethod.GET, new HttpEntity<>(this.getAuthHeader()), DghsEmployee.class).getBody();
    } catch (Exception e) {
      e.printStackTrace();
      throw new UserInformException(String.format("User not found with id [%s]", id));
    }
  }

  private HttpHeaders getAuthHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("X-Auth-Token", "c4ebc70a5a2d52bdab5b01f11414217ff12dde73b123d7d0cb1a87de3d80f243");
    headers.set("client-id", "191346");
    return headers;
  }

  public List<DghsEmployee> getDghsEmployeeList(Map<String, String> allParams) {
    try {
      var params = allParams.entrySet().stream().map(itm -> itm.getKey() + "=" + itm.getValue())
        .collect(Collectors.joining("&"));
      String url = String.format("%s/1.0/providers/list?%s", env.getProperty("dghs.api.hrm"), params);
      System.out.println(url);
      DghsEmployee[] employeeArrayList = new RestTemplate().exchange(url, HttpMethod.GET, new HttpEntity<>(this.getAuthHeader()), DghsEmployee[].class).getBody();
      return Arrays.asList(employeeArrayList);
    } catch (Exception e) {
      throw new RuntimeException("Error in DghsApiService::getDghsEmployeeList !!!");
    }
  }

}
