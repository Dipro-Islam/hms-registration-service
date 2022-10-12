package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeAccessDto;
import co.egen.somch.common.dto.registration_service.EmployeeAccessDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeAccessSearchDto;
import co.egen.somch.registration.entity.EmployeeAccess;
import co.egen.somch.registration.repository.EmployeeAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeAccessPredicateService;
import co.egen.somch.registration.service.predicate.EmployeeAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeAccessTransformService;
import co.egen.somch.registration.service.transform.EmployeeAccessTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;



@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeAccessService {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;
  private final EmployeeAccessRepository employeeAccessRepository;

  public EmployeeAccessDto save(EmployeeAccessDto employeeAccessDto) {
    EmployeeAccess employeeAccess = EmployeeAccessTransformService
      .mapEmployeeAccess(employeeAccessDto);
    EmployeeAccess employeeAccessDb = employeeAccessRepository.save(employeeAccess);
    return EmployeeAccessTransformService.mapEmployeeAccessDto(employeeAccessDb);
  }

  public Page<EmployeeAccessDto> searchEmployeeAccessPage(EmployeeAccessSearchDto employeeAccessSearchDto) {
    Predicate predicate = EmployeeAccessPredicateService.employeeAccessSearch(employeeAccessSearchDto);
    Pageable pageable = PageRequest.of(employeeAccessSearchDto.getPage(), employeeAccessSearchDto.getSize(),
      Sort.by("createdDate").descending());
    Page<EmployeeAccess> employeeResourceAccessPage = employeeAccessRepository.findAll(predicate, pageable);
    List<EmployeeAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
      .map(era -> EmployeeAccessTransformService.mapEmployeeAccessDto(era))
      .collect(Collectors.toList());
    return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
  }

}
