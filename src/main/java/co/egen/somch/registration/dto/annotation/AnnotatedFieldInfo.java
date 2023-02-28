package co.egen.somch.registration.dto.annotation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.lang.reflect.Field;

@NoArgsConstructor
@Getter
@Setter
//departmentRoom to departmentRoomDto => department to departmentDto
public class AnnotatedFieldInfo {

  private Field field;

  private Class sourceClazz;  //Department.class
  private Object sourceObject;  //department

  private Class targetClazz;    //DepartmentDto.class
  private Object targetObject;  //departmentDto

  public AnnotatedFieldInfo(Field field, Class sourceClazz, Object sourceObject, Class targetClazz, Object targetObject) {
    this.field = field;
    this.sourceClazz = sourceClazz;
    this.sourceObject = sourceObject;
    this.targetClazz = targetClazz;
    this.targetObject = targetObject;
  }
}