package co.egen.somch.registration.proxy.billing_service;

import co.egen.somch.common.dto.billing_service.DiscountAuthorityDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.feign.RegistrationMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.billing_service.dto.DiscountAuthoritySearchDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "billing-service",
  fallbackFactory = BillingAPIFallbackFactory.class,
  configuration = FeignProxyConfig.class)
public interface BillingAPI {

  @PostMapping(RegistrationMicroServiceUsingFeignApi.BillingServiceSearchDiscountAuthority)
  ResponseEntity<ApiResponse<List<DiscountAuthorityDto>>> searchDiscountAuthorityList(
      @RequestBody DiscountAuthoritySearchDto searchDto);

}
