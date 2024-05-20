package co.egen.somch.registration.service.cache;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.response.TotalRegistrationPatientTypeWiseResponse;
import co.egen.somch.registration.dto.response.TotalRegistrationResponse;
import co.egen.somch.registration.enums.CacheEnum;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.List;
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
      log.info("RETRIEVE Cache RegistrationDashboardCacheService::getTotalRegistrationGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), TotalRegistrationResponse.class);
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache RegistrationDashboardCacheService::getTotalRegistrationGetCache by key [{}]", hashKey);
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
      log.info("SET Cache LookupDetailCacheService::getTotalRegistrationSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache LookupDetailCacheService::getTotalRegistrationSetCache by key [{}]", hashKey);
    }
  }

  public List<TotalRegistrationPatientTypeWiseResponse> getPatientTypeWiseTotalRegistrationGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE from Cache RegistrationDashboardCacheService::getPatientTypeWiseTotalRegistrationGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache RegistrationDashboardCacheService::getPatientTypeWiseTotalRegistrationGetCache by key [{}]", hashKey);
      return List.of();
    }
  }

  public void getPatientTypeWiseTotalRegistrationSetCache(String hashKey, List<TotalRegistrationPatientTypeWiseResponse> list) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(list), 15, TimeUnit.MINUTES);
      }
      log.info("SET Cache LookupDetailCacheService::getPatientTypeWiseTotalRegistrationSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache LookupDetailCacheService::getPatientTypeWiseTotalRegistrationSetCache by key [{}]", hashKey);
    }
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION.name());
      log.info("Redis connection available");
      return true;
    } catch (Exception e) {
      log.error("Redis connection not available !!!");
      return false;
    }
  }

  public String createHashKey(PatientRegistrationSearchDto searchDto, CacheEnum cacheEnum) {
    if(ObjectUtils.isEmpty(searchDto.getStartDate())) {
      return cacheEnum.name();
    }
    int hashCode = searchDto.getStartDate().hashCode()+searchDto.getEndDate().hashCode();
    return cacheEnum.name().concat(String.valueOf(hashCode));
  }

  public boolean isKeyExists(String hashKey) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(hashKey));
  }
}
