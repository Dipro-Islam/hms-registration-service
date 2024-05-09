package co.egen.somch.registration.support;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Calendar;

@Aspect
@Component
@Slf4j
public class LogAspect {
  @Before("execution(* co.egen.somch.registration.controller..*.*(..))")
  public void executionTimeLogBefore(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    log.info("{}-> start: execution time: {}, memory used: {}", methodName, Calendar.getInstance().get(Calendar.MILLISECOND), (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
  }

  @After("execution(* co.egen.somch.registration.controller..*.*(..))")
  public void executionTimeLogAfter(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    log.info("{}-> end: execution time: {}, memory used: {}", methodName, Calendar.getInstance().get(Calendar.MILLISECOND), (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
  }
}
