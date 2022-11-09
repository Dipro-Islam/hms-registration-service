package co.egen.somch.registration.proxy.billing_service;

import co.egen.somch.common.dto.billing_service.DiscountAuthorityDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.proxy.billing_service.dto.DiscountAuthoritySearchDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BillingAPIFallbackFactory implements FallbackFactory<BillingAPI> {

  private final ApiResponseEntityFactory responseFactory;

  @Autowired
  public BillingAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
    this.responseFactory = responseFactory;
  }

  @Override
  public BillingAPI create(Throwable cause) {
    return new BillingAPI() {
      @Override
      public ResponseEntity<ApiResponse<List<DiscountAuthorityDto>>> searchDiscountAuthorityList(DiscountAuthoritySearchDto searchDto) {
        return responseFactory.errorResponse("BillingAPIFallbackFactory::searchDiscountAuthorityList billing_service ERROR");
      }
    };
  }
}
