package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class AppointmentQueueDisplayRoomPredicateService {
  private final static QLookupDetail ld = QLookupDetail.lookupDetail;

  public static Predicate appointmentQueueDisplayRoomPredicateSearch(AppointmentQueueDisplayRoomRequestSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getLookupEnumKey())) {
      builder.and(ld.lookupEnumKey.eq(searchDto.getLookupEnumKey()));
    }
    if (Objects.nonNull(searchDto.getLookupDetailId())) {
      builder.and(ld.id.eq(searchDto.getLookupDetailId()));
    }
    if (Objects.nonNull(searchDto.getSerial())) {
      builder.and(ld.serialNo.eq(searchDto.getSerial()));
    }

    builder.and(ld.enabled.eq(true));
    return builder;
  }

}
