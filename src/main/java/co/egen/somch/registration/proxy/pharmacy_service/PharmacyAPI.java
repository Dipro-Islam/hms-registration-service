package co.egen.somch.registration.proxy.pharmacy_service;

import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.RegistrationMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreDto;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreSearchDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "pharmacy-service",
    fallbackFactory = PharmacyAPIFallbackFactory.class,
    configuration = FeignProxyConfig.class)
public interface PharmacyAPI {

  //@PostMapping("/api/v1/pharmacy/store/search-list")
  @PostMapping(RegistrationMicroServiceUsingFeignApi.PharmacyAPIStoreSearch)
  ResponseEntity<ApiResponse<List<StoreDto>>> storeSearch(@RequestBody StoreSearchDto searchDto);

}
