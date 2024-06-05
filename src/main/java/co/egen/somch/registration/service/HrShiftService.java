package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.HrShiftDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.HrShiftSearchDto;
import co.egen.somch.registration.entity.HrShift;
import co.egen.somch.registration.entity.QHrShift;
import co.egen.somch.registration.repository.ShiftRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.HrShiftPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static co.egen.somch.common.utill.TransformUtil.copyList;
import static co.egen.somch.common.utill.TransformUtil.copyProp;

@Service
@RequiredArgsConstructor
public class HrShiftService {

  private final EntityManager entityManager;
  private final ShiftRepository shiftRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public HrShiftDto save(HrShiftDto hrShiftDto) {
    if (Objects.isNull(hrShiftDto)) {
      throw new UserInformException("hr shift info cannot be null");
    }
    if (Objects.isNull(hrShiftDto.getHrShiftEnumKey())) {
      throw new UserInformException("name cannot be null");
    }
    if (Objects.isNull(hrShiftDto.getShortName())) {
      throw new UserInformException("short name cannot be null");
    }
    if (Objects.isNull(hrShiftDto.getFromTime())) {
      throw new UserInformException("shift from time cannot be null");
    }
    if (Objects.isNull(hrShiftDto.getToTime())) {
      throw new UserInformException("shift to time cannot be null");
    }
    if (Objects.isNull(hrShiftDto.getEnabled())) {
      throw new UserInformException("enable shift info");
    }

//    hrShiftDto.setName(hrShiftDto.getName().trim());
    HrShiftSearchDto searchDto = HrShiftSearchDto.builder().build();
    searchDto.page = 0;
    searchDto.size = 10;
    List<HrShift> hrShiftList = retrieveShiftData(searchDto);

//    Optional<HrShift> optionalHrShift = hrShiftList.stream().filter(hrShift -> Objects.isNull(hrShiftDto.getId()) &&
//            hrShiftDto.getName().equalsIgnoreCase(hrShift.getName())).findFirst();
//    if (optionalHrShift.isPresent()) {
//      throw new UserInformException("Name already exists");
//    }

    HrShift hrShift = copyProp(hrShiftDto, HrShift.class);
    return copyProp(shiftRepository.save(hrShift), HrShiftDto.class);
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<HrShiftDto> search(HrShiftSearchDto searchDto) {
    Predicate predicate = HrShiftPredicateService.shiftPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QHrShift qHrShift = QHrShift.hrShift;
    final JPAQuery<HrShift> query = new JPAQuery<>(entityManager);
    List<HrShift> hrShiftList = query.from(qHrShift)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();

    List<HrShiftDto> shiftDtoList = copyList(hrShiftList, HrShiftDto.class);
    return new PageImpl<>(shiftDtoList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public List<HrShift> retrieveShiftData(HrShiftSearchDto searchDto) {
    Predicate predicate = HrShiftPredicateService.shiftPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QHrShift qHrShift = QHrShift.hrShift;
    final JPAQuery<HrShift> query = new JPAQuery<>(entityManager);
    return query.from(qHrShift)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();
  }


}
