package co.egen.somch.registration.service.cache;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class LookupDetailCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public List<LookupDetailByLookupEnumResponse<LookupDetailDto>> getAllLookupDetailPageByEnumKeyListGetCache() {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
//      for (String key : Objects.requireNonNull(redisTemplate.keys("*"))) {
//        System.out.println(key);
//      }
      return new ObjectMapper().readValue(valueOps.get("lookupDetail4"), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache LookupDetailCacheService::getAllLookupDetailPageByEnumKeyListGetCache");
      return List.of();
    }
  }

  public void getAllLookupDetailPageByEnumKeyListSetCache(List<LookupDetailByLookupEnumResponse<LookupDetailDto>> lookupDetailList) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      if (isRedisConnectionAvailable()) {
        Thread.sleep(5000);
        valueOps.set("lookupDetail4", new ObjectMapper().writeValueAsString(lookupDetailList), 1, TimeUnit.MINUTES);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache LookupDetailCacheService::getAllLookupDetailPageByEnumKeyListSetCache");
    }
  }


  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get("lookupDetail3");
      return true;
    } catch (Exception e) {
      return false;
    }
  }

}
