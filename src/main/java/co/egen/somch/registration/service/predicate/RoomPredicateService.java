package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class RoomPredicateService {

  private final static QRoom room = QRoom.room;
  private final static QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;

  public static Predicate roomPredicateSearch(RoomSearchDto roomSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    String searchTerm = roomSearchDto.getSearchTerm();
    if (!StringUtils.isBlank(searchTerm)) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(room.name.containsIgnoreCase(searchTerm));
      orBuilder.or(room.floorName.containsIgnoreCase(searchTerm));
      orBuilder.or(room.buildingName.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }
    if (!StringUtils.isBlank(roomSearchDto.getId())) {
      builder.and(room.id.eq(roomSearchDto.getId()));
    }
    if (CollectionUtils.isNotEmpty(roomSearchDto.getIdList())) {
      builder.and(room.id.in(roomSearchDto.getIdList()));
    }
    if (Objects.nonNull(roomSearchDto.getEnabled())) {
      builder.and(room.enabled.eq(roomSearchDto.getEnabled()));
    }
    return builder;
  }

  public static BooleanBuilder getAllRoomWithDepartmentListPredicate(RoomSearchDto roomSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    String searchTerm = roomSearchDto.getSearchTerm();
    if (!StringUtils.isBlank(searchTerm)) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(room.name.containsIgnoreCase(searchTerm));
      orBuilder.or(room.floorName.containsIgnoreCase(searchTerm));
      orBuilder.or(room.buildingName.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }
    if (!StringUtils.isBlank(roomSearchDto.getId())) {
      builder.and(room.id.eq(roomSearchDto.getId()));
    }
    if (CollectionUtils.isNotEmpty(roomSearchDto.getIdList())) {
      builder.and(room.id.in(roomSearchDto.getIdList()));
    }
    if (Objects.nonNull(roomSearchDto.getEnabled())) {
      builder.and(room.enabled.eq(roomSearchDto.getEnabled()));
    }
    if (CollectionUtils.isNotEmpty(roomSearchDto.getDepartmentIdList())) {
      builder.and(qDepartmentRoom.departmentId.in(roomSearchDto.getDepartmentIdList()));
    }
    return builder;
  }

}
