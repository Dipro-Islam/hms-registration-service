package co.egen.somch.registration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = {"co.egen.somch.common"})
@EnableAspectJAutoProxy
public class LoadComponent {
}
