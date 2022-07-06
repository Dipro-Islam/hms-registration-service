package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeBranchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeBranchSearchDto;
import co.egen.somch.registration.entity.EmployeeBranch;
import co.egen.somch.registration.entity.QEmployeeBranch;
import co.egen.somch.registration.repository.EmployeeBranchRepository;
import co.egen.somch.registration.service.enums.EmployeeBranchSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.registration.service.predicate.EmployeeBranchPredicateService.getEmployeeBranchPredicate;
import static co.egen.somch.registration.service.transform.EmployeeBranchTransformService.mapEmployeeBranch;
import static co.egen.somch.registration.service.transform.EmployeeBranchTransformService.mapEmployeeBranchDto;

@Service
@AllArgsConstructor
public class EmployeeBranchService {
  private final EmployeeBranchRepository employeeBranchRepository;
  private final EntityManager entityManager;

  public EmployeeBranchDto saveEmployeeBranch(EmployeeBranchDto employeeBranchDto) {
    EmployeeBranch employeeBranch = employeeBranchRepository.save(mapEmployeeBranch(new EmployeeBranch(), employeeBranchDto));
    return mapEmployeeBranchDto(employeeBranch, employeeBranchDto);
  }

  public Page<EmployeeBranchDto> searchEmployeeBranchPage(EmployeeBranchSearchDto searchDto) {
    Predicate predicate = getEmployeeBranchPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, EmployeeBranchSortKey.sortKeyMap);
    final QEmployeeBranch qEmployeeBranch = QEmployeeBranch.employeeBranch;
    final JPAQuery<EmployeeBranch> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(EmployeeBranch.class));
    List<EmployeeBranch> employeeBranchList = querydsl.applySorting(pageable.getSort(), query).from(qEmployeeBranch)
        .where(predicate)
        .fetch();
    List<EmployeeBranchDto> resultList = employeeBranchList.stream()
        .map(employeeBranch -> mapEmployeeBranchDto(employeeBranch, new EmployeeBranchDto()))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<EmployeeBranchDto> searchEmployeeBranchList(EmployeeBranchSearchDto searchDto) {
    Predicate predicate = getEmployeeBranchPredicate(searchDto);
    final QEmployeeBranch qEmployeeBranch = QEmployeeBranch.employeeBranch;
    final JPAQuery<EmployeeBranch> query = new JPAQuery<>(entityManager);
    List<EmployeeBranch> employeeBranchList = query.from(qEmployeeBranch)
        .where(predicate)
        .fetch();
    List<EmployeeBranchDto> resultList = employeeBranchList.stream()
        .map(employeeBranch -> mapEmployeeBranchDto(employeeBranch, new EmployeeBranchDto()))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }
}
