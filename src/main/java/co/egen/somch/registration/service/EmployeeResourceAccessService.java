package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeResourceAccessDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.entity.EmployeeResourceAccess;
import co.egen.somch.registration.repository.EmployeeResourceAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeResourceAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceAccessTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceAccessService {
	
	private final EmployeeResourceAccessRepository employeeResourceAccessRepository;
	
	public EmployeeResourceAccessDto save(EmployeeResourceAccessDto employeeResourceAccessDto) {
		EmployeeResourceAccess employeeResourceAccess= EmployeeResourceAccessTransformService.mapEmployeeResourceAccess(employeeResourceAccessDto);
		EmployeeResourceAccess employeeResourceAccessDb = employeeResourceAccessRepository.save(employeeResourceAccess);
		return EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(employeeResourceAccessDb);
	}
	
	
	public Page<EmployeeResourceAccessDto> searchEmployeeResourceAccessPage(EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		
		Predicate predicate = EmployeeResourceAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		
		Pageable pageable = PageRequest.of(employeeResourceAccessSearchDto.getPage(), employeeResourceAccessSearchDto.getSize(),
		                                   Sort.by("createdDate").descending());
		
		Page<EmployeeResourceAccess> employeeResourceAccessPage = employeeResourceAccessRepository.findAll(predicate, pageable);
		
		List<EmployeeResourceAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
			.map(era -> EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(era))
			.collect(Collectors.toList());
		
		return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
	}
	
	
	public Page<EmployeeResourceAccessDto> searchEmployeeResourceAccessList(EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		
		Predicate predicate = EmployeeResourceAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
		Iterable<EmployeeResourceAccess> employeeResourceAccessIterable =  employeeResourceAccessRepository.findAll(predicate);
		List<EmployeeResourceAccessDto> employeeResourceAccessDtoList = StreamSupport
			.stream(employeeResourceAccessIterable.spliterator(), true)
			.collect(Collectors.toList()).stream()
			.map(era -> EmployeeResourceAccessTransformService.mapEmployeeResourceAccessDto(era))
			.collect(Collectors.toList());
		
		return new PageImpl<>(employeeResourceAccessDtoList);
	}
	

	
	
}
