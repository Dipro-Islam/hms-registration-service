package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import javax.persistence.EntityManager;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("local")
public class DepartmentServiceMockTest {
	
	private DepartmentService departmentService;
	
	@Mock
	private EntityManager entityManager;
	
	@Mock
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private EntityValidationService entityValidationService;
	@Mock
	private ModelMapper modelMapper;
	@Mock
	private CurrentEmployeeProvider currentEmployeeProvider;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		//departmentRepository = mock(DepartmentRepository.class);
		departmentService =  new DepartmentService(entityManager, departmentRepository, entityValidationService, modelMapper, currentEmployeeProvider);
	}
	
	@Test
	public void getAllDepartmentListMockTest() {
		Department departmentT = new Department().setId("1").setName("mental");
		when(departmentRepository.getById("1")).thenReturn(departmentT);
		DepartmentDto departmentDtoT = departmentService.getDepartmentById("1");
		assertThat(departmentDtoT.getName(), is(equalTo(departmentT.getName())));
	}
}
