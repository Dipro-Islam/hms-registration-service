package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.dto.AuthResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class DepartmentControllerRestTest {
    
    @LocalServerPort
    private int port;
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    private String accessToken;
    
    @Test
    public void apiTest() {
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        MultiValueMap<String, String> map= new LinkedMultiValueMap<String, String>();
        map.add("grant_type", "password");
        map.add("username", "system-admin-shaiful");
        map.add("password", "123456");
        map.add("client_id", "somch-dev-client");
        map.add("client_secret", "GTiXng4w6246mkzS3Pc8kswQwS4Tior3");
        HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<MultiValueMap<String, String>>(map, headers);
        ResponseEntity<AuthResponse> responseEntity = restTemplate.postForEntity(
            "http://116.68.206.155:9010/auth/realms/somch-dev-realm/protocol/openid-connect/token", httpEntity , AuthResponse.class );
        System.out.println(responseEntity.getBody().getAccess_token());
        this.accessToken = responseEntity.getBody().getAccess_token();
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);
    
        HttpHeaders headers2 = new HttpHeaders();
        headers2.setContentType(MediaType.APPLICATION_JSON);
        headers2.set("Authorization", "Bearer "+this.accessToken);
        HttpEntity<Void> httpEntity2 = new HttpEntity<>(headers2);
        System.out.println(port);
        ResponseEntity<ApiResponse<DepartmentDto>> responseEntity2 = restTemplate.exchange(
            "http://localhost:" + port + "/api/v1/registration/department/a5079e98-888e-4883-ba60-7735c74f64b3", HttpMethod.GET,
            httpEntity2, new ParameterizedTypeReference<ApiResponse<DepartmentDto>>() {});

        System.out.println(responseEntity2.getBody().getData().getName());
        assertThat(responseEntity2.getBody().getData().getName()).isEqualTo("hello1");
        assertThat(responseEntity2.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseEntity2.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON_VALUE);
        
    }
    
}
