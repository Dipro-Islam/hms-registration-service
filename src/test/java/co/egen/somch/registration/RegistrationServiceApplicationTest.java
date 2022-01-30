package co.egen.somch.registration;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;


@SpringBootTest(classes = RegistrationServiceApplication.class)
@TestPropertySource(locations = "classpath:application-local.yml")
class RegistrationServiceApplicationTest {
	
	@Test
	public void contextLoads() {
	}
	
}
