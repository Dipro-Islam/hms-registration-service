package co.egen.somch.registration.service.query;

import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LookupDetailQueryService {

  private final EntityManager entityManager;

  public List<LookupDetail> getAllLookupDetailPageByEnumKeyList(LookupDetailSearchDto lookupDetailSearchDto) {
    final QLookupDetail ld = QLookupDetail.lookupDetail;
    final QLookupDetail ldp = new QLookupDetail("ldp");
    final JPAQuery<LookupDetail> query = new JPAQuery<>(entityManager);
  /*BooleanBuilder bb = new BooleanBuilder();
  if (!CollectionUtils.isEmpty(lookupDetailSearchDto.getLookupEnumKeyList())) {
    bb.and(ld.id.in(lookupDetailSearchDto.getSearchTerm()));
  }*/
   return query.from(ld)
      .leftJoin(ld.parentLookupDetail, ldp)
      .where(ld.enabled.eq(true).and(ld.lookupEnumKey.in(lookupDetailSearchDto.getLookupEnumKeyList())))
      .fetch();
  }


}
