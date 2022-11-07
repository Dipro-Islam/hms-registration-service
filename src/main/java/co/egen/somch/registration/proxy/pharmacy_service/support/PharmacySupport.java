package co.egen.somch.registration.proxy.pharmacy_service.support;


import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.pharmacy_service.PharmacyAPI;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreDto;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreSearchDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PharmacySupport {

  private final PharmacyAPI pharmacyAPI;

  public PharmacySupport(PharmacyAPI pharmacyAPI) {
    this.pharmacyAPI = pharmacyAPI;
  }

  public List<StoreDto> search(StoreSearchDto searchDto) {
    ApiResponse<List<StoreDto>> apiRes = pharmacyAPI.storeSearch(searchDto).getBody();

    return apiRes.getData();
  }

}
