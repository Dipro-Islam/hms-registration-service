package co.egen.somch.registration.dto.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface SetNull {

  int value1() default 1;
  String value2() default "";
  int value() default 0;

  //Object value() default null;
}
