package co.egen.somch.registration.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class SmsService {

  public void sendSms(String mobile, String otp, int expired) {
    RestTemplate restTemplate = new RestTemplate();
    Map<String, String> params = new HashMap<>();
    params.put("to", mobile);
    params.put("token", "0b4455f4533d5a56d6de53db180446c2");
    params.put("message", "Your otp is: " + otp + " .It will expire after " + expired + " minutes.");
    String fooResourceUrl = "http://api.greenweb.com.bd/api.php?token={token}&to={to}&message={message}";
    ResponseEntity<String> response = restTemplate.getForEntity(fooResourceUrl, String.class, params);
    if (!response.getStatusCode().equals(HttpStatus.OK)) {
      throw new RuntimeException("SMS is not send successfully");
    }
  }
}
