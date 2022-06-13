package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class AppointmentQueueDisplayRoomPredicateService {
  private final static QLookupDetail ld = QLookupDetail.lookupDetail;

  public static Predicate appointmentQueueDisplayRoomPredicateSearch(AppointmentQueueDisplayRoomRequestSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getLookupDetailId())) {
      builder.and(ld.id.eq(searchDto.getLookupDetailId()));
    }

    builder.and(ld.enabled.eq(true));
    return builder;
  }

}
