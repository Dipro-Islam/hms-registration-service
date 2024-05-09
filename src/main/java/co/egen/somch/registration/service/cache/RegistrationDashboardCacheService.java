package co.egen.somch.registration.service.cache;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.response.TotalRegistrationResponse;
import co.egen.somch.registration.enums.CacheEnum;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;


@Service
@RequiredArgsConstructor
@Slf4j
public class RegistrationDashboardCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public TotalRegistrationResponse getTotalRegistrationGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      return objectMapper.readValue(valueOps.get(hashKey), TotalRegistrationResponse.class);
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache RegistrationDashboardCacheService::getTotalRegistrationGetCache");
      return TotalRegistrationResponse.builder().build();
    }
  }

  public void getTotalRegistrationSetCache(String hashKey, TotalRegistrationResponse registrationResponse) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(registrationResponse), 5, TimeUnit.MINUTES);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache LookupDetailCacheService::getTotalRegistrationSetCache");
    }
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION.name());
      return true;
    } catch (Exception e) {
      return false;
    }
  }

  public String createHashKey(PatientRegistrationSearchDto searchDto) {
    if(ObjectUtils.isEmpty(searchDto.getStartDate())) {
      return CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION.name();
    }
    int hashCode = searchDto.getStartDate().hashCode()+searchDto.getEndDate().hashCode();
    return CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION.name().concat(String.valueOf(hashCode));
  }

  public boolean isKeyExists(String hashKey) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(hashKey));
  }
}
