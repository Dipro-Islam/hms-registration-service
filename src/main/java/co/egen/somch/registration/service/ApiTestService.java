package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.registration.dto.annotation.AnnotatedFieldInfo;
import co.egen.somch.registration.dto.annotation.ToDto;
import co.egen.somch.registration.dto.annotation.ToDtoList;
import co.egen.somch.registration.entity.*;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ApiTestService {

  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public Page<DepartmentDto> test1() {
    final QDepartment qDepartment = QDepartment.department;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);
    Pageable pageable = PageRequest.of(0, 10, Sort.by("createdDate").descending());
    var withRoom = false;
    var withDepartmentRoom = false;
    var t = query.from(qDepartment);
    if (withDepartmentRoom) t.leftJoin(qDepartment.departmentRoomList, qDepartmentRoom).fetchJoin();
    if (withRoom) t.leftJoin(qDepartmentRoom.room, qRoom).fetchJoin();
    var departmentList = t
      .where(qDepartment.id.ne(""))
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qDepartment.createdDate.desc())
      .fetch();
    return new PageImpl<>(copyList(departmentList, DepartmentDto.class), pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<DepartmentRoomDto> test2() {
    final QDepartment qDepartment = QDepartment.department;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    Pageable pageable = PageRequest.of(0, 3, Sort.by("createdDate").descending());
    var withRoom = false;
    var withDepartment = false;
    var t = query.from(qDepartmentRoom);
    if (withDepartment) t.leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin();
    if (withRoom) t.leftJoin(qDepartmentRoom.room, qRoom).fetchJoin();

    var departmentRoomList = t
      .where(qDepartment.id.ne(""))
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qDepartment.createdDate.desc())
      .fetch();
    return new PageImpl<>(copyList(departmentRoomList, DepartmentRoomDto.class), pageable, query.fetchCount());
  }

  public List<AnnotatedFieldInfo> getAnnotatedFieldInfoListForToDto(Object sourceObject, Class sourceClazz) {
    List<AnnotatedFieldInfo> fieldList = new ArrayList<>();
    for (Field field : sourceClazz.getDeclaredFields()) {
      if (field.isAnnotationPresent(ToDto.class) && !List.class.isAssignableFrom(field.getType())) {
        fieldList.add(new AnnotatedFieldInfo(field, sourceClazz, sourceObject, field.getAnnotation(ToDto.class).value(), null));
      }
    }
    return fieldList;
  }

  // department DepartmentDto.class
  public <X, Y> Y copyProp(X sourceObject, Class<Y> targetClazz) {
    if (Objects.isNull(sourceObject)) return null;
    //todo check proxy object and return null;
    try {
      var targetObject = targetClazz.newInstance();
      BeanUtils.copyProperties(sourceObject, targetObject);  //source, target
      List<AnnotatedFieldInfo> annotatedFieldInfoListForToDto
        = this.getAnnotatedFieldInfoListForToDto(sourceObject, sourceObject.getClass());
      for (AnnotatedFieldInfo annotatedFieldInfoForToDto : annotatedFieldInfoListForToDto) {
        var t5 = copyProp(annotatedFieldInfoForToDto.getSourceObject(), annotatedFieldInfoForToDto.getTargetClazz());
        annotatedFieldInfoForToDto.getField().set(annotatedFieldInfoForToDto.getTargetObject(),t5);
      }
      return targetObject;
    } catch (InstantiationException | IllegalAccessException e) {
      e.printStackTrace();
      return null;
    }
  }

  public <X, Y> List<Y> copyList(List<X> list, Class<Y> clazz) {
    return list.parallelStream().map(e -> copyProp(e, clazz)).collect(Collectors.toList());
  }

  /*public List<AnnotatedFieldInfo> getToDtoListAnnotatedFieldList(Class clazz) {
    List<AnnotatedFieldInfo> fieldList = new ArrayList<>();
    for (Field field : clazz.getDeclaredFields()) {
      if (field.isAnnotationPresent(ToDtoList.class) && List.class.isAssignableFrom(field.getType())) {
        var t = field.getAnnotation(ToDtoList.class).value();
        fieldList.add(new AnnotatedFieldInfo(field, t));
      }
    }
    return fieldList;
  }*/


}