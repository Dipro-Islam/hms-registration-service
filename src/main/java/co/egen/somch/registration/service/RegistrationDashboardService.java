package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.dto.response.TotalRegistrationPatientTypeWiseResponse;
import co.egen.somch.registration.dto.response.TotalRegistrationResponse;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.enums.CacheEnum;
import co.egen.somch.registration.service.cache.RegistrationDashboardCacheService;
import co.egen.somch.registration.service.query.PatientRegInfoQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.registration.enums.CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION;
import static co.egen.somch.registration.enums.CacheEnum.REG_DASHBOARD_TOTAL_REGISTRATION_PATIENT_TYPE_WISE;

@Service
@RequiredArgsConstructor
public class RegistrationDashboardService {

  private final PatientRegInfoQueryService patientRegInfoQueryService;
  private final RegistrationDashboardCacheService registrationDashboardCacheService;

  public TotalRegistrationResponse getTotalRegistration(PatientRegistrationSearchDto searchDto) {
    String hashKey = registrationDashboardCacheService.createHashKey(searchDto, REG_DASHBOARD_TOTAL_REGISTRATION);
    if(registrationDashboardCacheService.isRedisConnectionAvailable() && registrationDashboardCacheService.isKeyExists(hashKey)) {
      return registrationDashboardCacheService.getTotalRegistrationGetCache(hashKey);
    }
    List<PatientRegInfo> patientRegInfoList = patientRegInfoQueryService.searchList(searchDto);
    var response = TotalRegistrationResponse.builder()
      .startDate(searchDto.getStartDate())
      .startDateFormatted(DateUtility.formatDate(searchDto.getStartDate()))
      .endDate(searchDto.getEndDate())
      .endDateFormatted(DateUtility.formatDate(searchDto.getEndDate()))
      .totalRegistration(patientRegInfoList.size())
      .build();
    registrationDashboardCacheService.getTotalRegistrationSetCache(hashKey, response);
    return response;
  }

  public List<TotalRegistrationPatientTypeWiseResponse> getPatientTypeWiseTotalRegistration(
    PatientRegistrationSearchDto searchDto) {
    String hashKey = registrationDashboardCacheService.createHashKey(searchDto, REG_DASHBOARD_TOTAL_REGISTRATION_PATIENT_TYPE_WISE);
    if(registrationDashboardCacheService.isRedisConnectionAvailable() && registrationDashboardCacheService.isKeyExists(hashKey)) {
      return registrationDashboardCacheService.getPatientTypeWiseTotalRegistrationGetCache(hashKey);
    }

    Map<PatientTypeEnum, List<PatientRegInfo>> patientRegInfoGroupByPatientType = patientRegInfoQueryService.searchList(searchDto).stream()
        .collect(Collectors.groupingBy(PatientRegInfo::getPatientTypeEnumKey));
    List<TotalRegistrationPatientTypeWiseResponse> responseList = patientRegInfoGroupByPatientType.entrySet().stream()
      .map(itm -> TotalRegistrationPatientTypeWiseResponse.builder()
        .startDate(searchDto.getStartDate())
        .startDateFormatted(DateUtility.formatDate(searchDto.getStartDate()))
        .endDate(searchDto.getEndDate())
        .endDateFormatted(DateUtility.formatDate(searchDto.getEndDate()))
        .patientTypeEnumKey(itm.getKey())
        .patientTypeEnumValue(itm.getKey().getValue())
        .totalRegistration(itm.getValue().size())
        .build()).sorted(Comparator.comparing(TotalRegistrationPatientTypeWiseResponse::getPatientTypeEnumValue,
        Comparator.nullsFirst(Comparator.naturalOrder())))
      .collect(Collectors.toList());
    registrationDashboardCacheService.getPatientTypeWiseTotalRegistrationSetCache(hashKey, responseList);
    return responseList;
  }

}
