package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import javax.persistence.EntityManager;
import java.util.Optional;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("local")
public class DepartmentServiceTest {
	
	private DepartmentService departmentService;
	
	@Mock
	private EntityManager entityManager;
	
	@Autowired
	private DepartmentRepository departmentRepository;

  @Autowired
  private EntityValidationService entityValidationService;
	
	@Mock
	private Department department;
	
	@Mock
	private DepartmentDto departmentDto;
	@Mock
	private ModelMapper modelMapper;
	@Mock
	private CurrentEmployeeProvider currentEmployeeProvider;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		departmentService = new DepartmentService(entityManager, departmentRepository, entityValidationService,modelMapper, currentEmployeeProvider);
		//department = mock(Department.class);
	}
	
	@Test
	public void getAllDepartmentListTest(){
		assertThat(departmentService.getAllDepartmentPage(null).getContent().get(0).getId(),
		           is(equalTo("159ad85c-300e-4096-8b0f-546976190655")));
	}

	@Test
	public void findByIdTest(){
		when(departmentRepository.findById(Mockito.any())).thenReturn(Optional.of(department));
		DepartmentDto departmentDto2 = departmentService.getDepartmentById(Mockito.any());
		assertThat(departmentDto2, is(equalTo(departmentDto)));
	}
	
	@Test
	public void shouldCallDeleteMethodOfProductRepository_whenDeleteProductIsCalled()  {
		doNothing().when(departmentRepository).deleteById(Mockito.any());
		DepartmentRepository my = Mockito.mock(DepartmentRepository.class);
		departmentService.disableDepartment(Mockito.any());
		verify(departmentRepository, times(1)).deleteById("5");
	}
	
	@Test
	public void shouldThrowNullPointerException_whenGetProductByIdIsCalledWithoutContext() throws Exception {
		DepartmentDto departmentDtoDb = departmentService.getDepartmentById("159ad85c-300e-4096-8b0f-546976190655");
		assertThat(departmentDtoDb, is(equalTo(departmentDto)));
	}
	public void shouldThrowNullPointerException_whenSaveProductIsCalledWithoutContext() throws Exception {
		Mockito.doReturn(department).when(departmentRepository).save(department);
		DepartmentDto savedDepartmentDto = departmentService.saveDepartment(departmentDto);
		assertThat(savedDepartmentDto, is(equalTo(department)));
	}
	
	@Test
	public void shouldVerifyThatGetProductByIdIsCalled() throws Exception {
		Mockito.doReturn(department).when(departmentService).getDepartmentById(Mockito.any());
		DepartmentDto d = departmentService.getDepartmentById(Mockito.any());
		Mockito.verify(departmentService).getDepartmentById(Mockito.any());
	}

}
