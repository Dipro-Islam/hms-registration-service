package co.egen.somch.registration.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.MultiCollectionUtil;
import co.egen.somch.registration.controller.request_dto.RoleApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.entity.QRoleApiInfo;
import co.egen.somch.registration.entity.RoleApiInfo;
import co.egen.somch.registration.repository.RoleApiInfoRepository;
import co.egen.somch.registration.service.predicate.RoleApiInfoPredicateService;
import co.egen.somch.registration.service.transform.RoleApiInfoTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleApiInfoService {

  private final EntityManager entityManager;
  private final RoleApiInfoRepository roleApiInfoRepository;
  private final RoleService roleService;

  @org.springframework.transaction.annotation.Transactional
  public RoleApiInfoDto saveRoleApiInfo(RoleApiInfoDto roleApiInfoDto) {
    RoleApiInfo roleApiInfo = RoleApiInfoTransformService.toRoleApiInfo(roleApiInfoDto);
    RoleApiInfo savedRoleApiInfo = roleApiInfoRepository.save(roleApiInfo);
    return RoleApiInfoTransformService.toRoleApiInfoDto(savedRoleApiInfo);
  }

  @org.springframework.transaction.annotation.Transactional
  public List<RoleApiInfoDto> saveRoleApiInfoList(List<RoleApiInfoDto> roleApiInfoDtoList) {
    //get apiInfo id list of roleApiInfoList for Db by role id of roleApiInfoDtoList.get(0).getRoleDto().getId()
    final QRoleApiInfo qRoleApiInfo = QRoleApiInfo.roleApiInfo;
    final JPAQuery<RoleApiInfo> query = new JPAQuery<>(entityManager);
    var roleApiInfoListFromDb = query.from(qRoleApiInfo)
      .where(qRoleApiInfo.roleId.eq(roleApiInfoDtoList.get(0).getRoleDto().getId())).fetch();
    var roleApiInfoIdListFromDb = roleApiInfoListFromDb.parallelStream()
      .map(ra -> ra.getId()).collect(Collectors.toList());
    var roleApiInfoIdList = roleApiInfoDtoList.parallelStream().map(ra -> ra.getId())
      .collect(Collectors.toList());
    //those apiInfo id list who are not in current roleApiInfoDtoList but in db should be deleted
    var notInRoleApiInfoIdListButInDb = MultiCollectionUtil
      .getUniqueElementListOfFirstListBySecondList(roleApiInfoIdListFromDb, roleApiInfoIdList);
    roleApiInfoRepository.deleteAllById(notInRoleApiInfoIdListButInDb);
    //those are newly add should be added
    var notInDbButInRoleApiInfoIdList = MultiCollectionUtil.getUniqueElementListOfFirstListBySecondList(roleApiInfoIdList, roleApiInfoIdListFromDb);
    var roleApiInfoDtoList2 = roleApiInfoDtoList.stream().filter(e -> notInDbButInRoleApiInfoIdList.contains(e.getId())).collect(Collectors.toList());
    var roleApiInfoList2 = RoleApiInfoTransformService.toRoleApiInfoList(roleApiInfoDtoList2);

    List<RoleApiInfo> roleApiInfoList3 = new ArrayList<>();
    roleApiInfoList2.forEach(e1 -> {
      if (!roleApiInfoList2.stream().filter(e2 -> e2.getApiInfoId().equals(e1.getApiInfoId())).findFirst().isPresent()) {
        roleApiInfoList3.add(e1);
      }
    });
    var savedRoleApiInfoList = roleApiInfoRepository.saveAll(roleApiInfoList3);
    return RoleApiInfoTransformService.toRoleApiInfoDtoList(savedRoleApiInfoList);
  }

  @org.springframework.transaction.annotation.Transactional
  public RoleApiInfoDto updateRoleApiInfo(String id, RoleApiInfoDto roleApiInfoDto) {
    return null;
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableRoleApiInfo(String id) {
    Optional<RoleApiInfo> roleApiInfoOptional = roleApiInfoRepository.findById(id);
    if (roleApiInfoOptional.isEmpty()) {
      throw new UserInformException(String.format("RoleApiInfo not found with id [%s]", id));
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
