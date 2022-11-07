package co.egen.somch.registration.proxy.pharmacy_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreDto;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreSearchDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PharmacyAPIFallbackFactory implements FallbackFactory<PharmacyAPI> {

  private final ApiResponseEntityFactory responseFactory;

  @Autowired
  public PharmacyAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
    this.responseFactory = responseFactory;
  }

  @Override
  public PharmacyAPI create(Throwable cause) {
    return new PharmacyAPI() {
      @Override
      public ResponseEntity<ApiResponse<List<StoreDto>>> storeSearch(StoreSearchDto searchDto) {
        return responseFactory.errorResponse("PharmacyAPIFallbackFactory::search of pharmacy_service ERROR");
      }
    };
  }
}
