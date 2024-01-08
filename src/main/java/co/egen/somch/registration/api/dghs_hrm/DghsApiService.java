package co.egen.somch.registration.api.dghs_hrm;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class DghsApiService {

  private final Environment env;

  public DghsEmployee getDghsEmployeeById(String id) {
    try {
      String url = String.format("%s/1.0/providers/%s.json", env.getProperty("dghs.api.hrm"), id);
      return new RestTemplate().exchange(url, HttpMethod.GET, new HttpEntity<>(this.getAuthHeader()), DghsEmployee.class).getBody();
    } catch (Exception e) {
      throw new RuntimeException("Error in DghsApiService::getDghsEmployeeById !!!");
    }
  }


  private HttpHeaders getAuthHeader() {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("X-Auth-Token", "c4ebc70a5a2d52bdab5b01f11414217ff12dde73b123d7d0cb1a87de3d80f243");
    headers.set("client-id", "191346");
    return headers;
  }
}
