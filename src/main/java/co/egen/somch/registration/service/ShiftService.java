package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.ShiftDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.ShiftSearchDto;
import co.egen.somch.registration.entity.QShift;
import co.egen.somch.registration.entity.Shift;
import co.egen.somch.registration.repository.ShiftRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.ShiftPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

import static co.egen.somch.common.utill.TransformUtil.copyList;
import static co.egen.somch.common.utill.TransformUtil.copyProp;

@Service
@RequiredArgsConstructor
public class ShiftService {

  private final EntityManager entityManager;
  private final ShiftRepository shiftRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public ShiftDto save(ShiftDto shiftDto) {
    if (Objects.isNull(shiftDto)) {
      throw new UserInformException("shift info cannot be null");
    }
    if (Objects.isNull(shiftDto.getShiftName())) {
      throw new UserInformException("shift name cannot be null");
    }
    if (Objects.isNull(shiftDto.getShortName())) {
      throw new UserInformException("short name cannot be null");
    }
    if (Objects.isNull(shiftDto.getFromTime())) {
      throw new UserInformException("shift from time cannot be null");
    }
    if (Objects.isNull(shiftDto.getToTime())) {
      throw new UserInformException("shift to time cannot be null");
    }
    if (Objects.isNull(shiftDto.getEnabled())) {
      throw new UserInformException("enable shift info");
    }
    Shift shift = copyProp(shiftDto, Shift.class);
    return copyProp(shiftRepository.save(shift), ShiftDto.class);
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<ShiftDto> search(ShiftSearchDto searchDto) {
    Predicate predicate = ShiftPredicateService.shiftPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QShift qshift = QShift.shift;
    final JPAQuery<Shift> query = new JPAQuery<>(entityManager);
    List<Shift> shiftList = query.from(qshift)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();

    List<ShiftDto> shiftDtoList = copyList(shiftList, ShiftDto.class);
    return new PageImpl<>(shiftDtoList, pageable, query.fetchCount());
  }
}
