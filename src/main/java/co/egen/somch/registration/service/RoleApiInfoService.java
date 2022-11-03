package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.RoleApiInfoSearchDto;
import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.entity.ApiInfo;
import co.egen.somch.registration.entity.QRoleApiInfo;
import co.egen.somch.registration.entity.Role;
import co.egen.somch.registration.entity.RoleApiInfo;
import co.egen.somch.registration.repository.RoleApiInfoRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.RoleApiInfoPredicateService;
import co.egen.somch.registration.service.transform.RoleApiInfoTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleApiInfoService {

  private final EntityManager entityManager;
  private final RoleApiInfoRepository roleApiInfoRepository;
  private final RoleService roleService;

  public RoleApiInfoDto saveRoleApiInfo(RoleApiInfoDto roleApiInfoDto) {
    RoleApiInfo roleApiInfo = RoleApiInfoTransformService.toRoleApiInfo(roleApiInfoDto);
    RoleApiInfo savedRoleApiInfo = roleApiInfoRepository.save(roleApiInfo);
    return RoleApiInfoTransformService.toRoleApiInfoDto(savedRoleApiInfo);
  }

  public List<RoleApiInfoDto> saveRoleApiInfoList(List<RoleApiInfoDto> roleApiInfoDtoList) {

    // get all dbRoleApiInfoList by crnt role from db
    // those who are not in roleApiInfoDtoList remove those dbRoleApiInfoList
    // those who are new in roleApiInfoDtoList(check by dbRoleApiInfoList) save those to db

    var roleIdList = roleApiInfoDtoList.parallelStream()
      .filter(rad -> !Objects.isNull(rad.getRoleDto().getId()) && !Objects.isNull(rad.getApiInfoDto().getId()) )
      .map(rad->  rad.getRoleDto().getId() )
      .collect(Collectors.toList());

    final QRoleApiInfo qRoleApiInfo = QRoleApiInfo.roleApiInfo;
    final JPAQuery<RoleApiInfo> query = new JPAQuery<>(entityManager);

    var dbRoleApiInfoList = query.from(qRoleApiInfo)
      .where(qRoleApiInfo.roleId.in(roleIdList)).fetch();



    var roleApiInfoList = roleApiInfoDtoList.parallelStream()
      .filter(rad -> !Objects.isNull(rad.getRoleDto().getId()) && !Objects.isNull(rad.getApiInfoDto().getId()) )
      .map(rad->  new RoleApiInfo().setRole(new Role(rad.getRoleDto().getId())).setApiInfo(new ApiInfo(rad.getApiInfoDto().getId()))  )
      .collect(Collectors.toList());

    var savedRoleApiInfoList = roleApiInfoRepository.saveAll(roleApiInfoList);
    return savedRoleApiInfoList.parallelStream().map(e-> RoleApiInfoTransformService.toRoleApiInfoDto(e)).collect(Collectors.toList());
  }

  public RoleApiInfoDto updateRoleApiInfo(String id, RoleApiInfoDto roleApiInfoDto) {
    return null;
  }

  public void disableRoleApiInfo(String id) {
    Optional<RoleApiInfo> roleApiInfoOptional = roleApiInfoRepository.findById(id);
    if (roleApiInfoOptional.isEmpty()) {
      throw new NotFoundException(String.format("RoleApiInfo not found with id [%s]", id));
    }
    roleApiInfoOptional.ifPresent(roleApiInfo -> {
      roleApiInfo.setEnabled(false);
      roleApiInfoRepository.save(roleApiInfo);
    });
  }

  public Page<RoleApiInfoDto> searchRoleApiInfo(RoleApiInfoSearchDto roleApiInfoSearchDto) {

    final QRoleApiInfo qRoleApiInfo = QRoleApiInfo.roleApiInfo;
    final JPAQuery<RoleApiInfo> query = new JPAQuery<>(entityManager);

    Predicate predicate = RoleApiInfoPredicateService.roleApiInfoSearch(roleApiInfoSearchDto);
    Pageable pageable = PageRequest.of(roleApiInfoSearchDto.getPage(), roleApiInfoSearchDto.getSize(),
      Sort.by("createdDate").descending());

    var roleApiInfoList = query.from(qRoleApiInfo)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qRoleApiInfo.createdDate.desc())
      .fetch();

    List<RoleApiInfoDto> roleApiInfoDtoList = roleApiInfoList.stream()
      .map(RoleApiInfoTransformService::toRoleApiInfoDto)
      .collect(Collectors.toList());

    return new PageImpl<>(roleApiInfoDtoList, pageable, query.fetchCount());
  }


}
