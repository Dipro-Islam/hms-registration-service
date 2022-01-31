package co.egen.somch.registration.proxy.authorization_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeAclDto;
import co.egen.somch.registration.dto.EmployeeAttributeDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.LinkedHashMap;
import java.util.Set;

@Service
@Transactional
@Slf4j
public class AuthorizationServiceProxyImpl {
	
	private final AuthorizationServiceProxy authorizationServiceProxy;
	private final EmployeeRoomRepository employeeRoomRepository;
	
	@Autowired
	public AuthorizationServiceProxyImpl(
		AuthorizationServiceProxy authorizationServiceProxy,
		EmployeeRoomRepository employeeRoomRepository) {
		this.authorizationServiceProxy = authorizationServiceProxy;
		this.employeeRoomRepository = employeeRoomRepository;
	}
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	private void updateEmployeeAttribute(Employee employee) {
		Set<String> roomstr = Set.of("101", "102");
		EmployeeAttributeDto employeeAttributeDto = new EmployeeAttributeDto();
		employeeAttributeDto.setEmailAddress("");
		employeeAttributeDto.setKeycloakUserId(employee.getKeycloakEmployeeId());
		employeeAttributeDto.setRoomIdList(roomstr);
		ResponseEntity<ApiResponse<EmployeeAttributeDto>> res = authorizationServiceProxy.updateEmployeeAttribute(employeeAttributeDto);
		System.out.println(res.getBody().getData().getEmailAddress());
	}
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	public void updateEmployeeRoomAttribute(Employee employee) {
        Set<String> roomstr = Set.of("101", "102");
		EmployeeAttributeDto employeeAttributeDto = new EmployeeAttributeDto();
        employeeAttributeDto.setEmailAddress("");
        employeeAttributeDto.setKeycloakUserId(employee.getKeycloakEmployeeId());
        employeeAttributeDto.setRoomIdList(roomstr);
		ResponseEntity<ApiResponse<EmployeeAttributeDto>> res = authorizationServiceProxy.updateEmployeeAttribute(employeeAttributeDto);
		System.out.println(res.getBody().getData().getEmailAddress());
    }
	

}
