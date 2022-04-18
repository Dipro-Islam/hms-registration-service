package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class RoomPredicateService {
  private final static QRoom room = QRoom.room;
  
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
    builder.and(room.enabled.eq(true));
    return builder;
  }
  
}
