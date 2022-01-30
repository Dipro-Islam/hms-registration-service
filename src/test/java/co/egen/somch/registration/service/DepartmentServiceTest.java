package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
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
public class DepartmentServiceTest {
	
	private DepartmentService departmentService;
	
	@Mock
	private EntityManager entityManager;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Mock
	private Department department;
	
	@Mock
	private DepartmentDto departmentDto;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		departmentService = new DepartmentService(entityManager, departmentRepository);
	}
	
	@Test
	public void greetTest(){
		//when(departmentService.greet()).thenReturn("Hello, World");
		assertThat(departmentService.getAllDepartmentList().get(0).getId(), is(equalTo("159ad85c-300e-4096-8b0f-546976190655")));
	}
	
	/*@Test
	public void shouldThrowNullPointerException_whenGetProductByIdIsCalledWithoutContext() throws Exception {
		DepartmentDto departmentDtoDb = departmentService.getDepartmentById("159ad85c-300e-4096-8b0f-546976190655");
		assertThat(departmentDtoDb, is(equalTo(departmentDto)));
	}
	*/
	/*public void shouldThrowNullPointerException_whenSaveProductIsCalledWithoutContext() throws Exception {
		Mockito.doReturn(department).when(departmentRepository).save(department);
		DepartmentDto savedDepartmentDto = departmentService.saveDepartment(departmentDto);
		assertThat(savedDepartmentDto, is(equalTo(department)));
	}
	
	@Test
	public void shouldVerifyThatGetProductByIdIsCalled() throws Exception {
		Mockito.doReturn(department).when(departmentService).getProductById(5);
		Department retrievedProduct = departmentService.getProductById(5);
		Mockito.verify(departmentService).getProductById(5);
	}
	@Test
	public void shouldVerifyThatSaveProductIsNotCalled() throws Exception {
		Mockito.doReturn(department).when(departmentService).getProductById(5);
		Department retrievedProduct = departmentService.getProductById(5);
		Mockito.verify(departmentService,never()).saveProduct(department);
	}*/
}
