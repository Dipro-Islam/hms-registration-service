package co.egen.somch.registration;

import co.egen.somch.registration.RegistrationServiceApplication;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = RegistrationServiceApplication.class)
@TestPropertySource(locations = "classpath:application-local.yml")
@WebAppConfiguration
class RegistrationServiceApplicationTest {

    /*@Test
    public void contextLoads() {
    
    }*/
}
