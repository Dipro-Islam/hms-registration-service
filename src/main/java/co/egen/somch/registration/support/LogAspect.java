package co.egen.somch.registration.support;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {
//  @Pointcut("execution(co.egen.somch.registration.service.*.*(..))")
//  public void serviceMethods() {
//  }

  //  @Before("serviceMethods()")
  @Before("execution(* co.egen.somch.registration.service..*.*(..))")
  public void printLogStatementsBefore(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    System.out.println(methodName + " before advice");
  }

  @After("execution(* co.egen.somch.registration.service..*.*(..))")
  public void printLogStatementsAfter(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    System.out.println(methodName + " after advice");
  }
}
