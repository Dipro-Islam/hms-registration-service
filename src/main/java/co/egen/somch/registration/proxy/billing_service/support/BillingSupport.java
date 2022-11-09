package co.egen.somch.registration.proxy.billing_service.support;


import co.egen.somch.common.dto.billing_service.DiscountAuthorityDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.billing_service.request.TicketInvoiceRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.billing_service.BillingAPI;
import co.egen.somch.registration.proxy.billing_service.dto.DiscountAuthoritySearchDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BillingSupport {
  private final BillingAPI billingAPI;

  public BillingSupport(BillingAPI billingAPI) {
    this.billingAPI = billingAPI;
  }

  public List<DiscountAuthorityDto> searchDiscountAuthority(DiscountAuthoritySearchDto searchDto) {

    var apiRes = billingAPI.searchDiscountAuthorityList(searchDto)
        .getBody();

    return Optional.of(apiRes.getData())
      .orElseThrow(() -> new RuntimeException("searchDiscountAuthorityList in billing service."));
  }

}
