package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.dto.registration_service.DepartmentSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Objects;

public class DepartmentPredicateService {

  private final static QDepartment dept = QDepartment.department;

  public static Predicate departmentSearch(DepartmentSearchDto departmentSearchDto) {

    String searchTerm = departmentSearchDto.getSearchTerm();

    BooleanBuilder builder = new BooleanBuilder();

    if (!CollectionUtils.isEmpty(departmentSearchDto.getIdList())) {
      builder.and(dept.id.in(departmentSearchDto.getIdList()));
    }
    if (!CollectionUtils.isEmpty(departmentSearchDto.getNameList())) {
      builder.and(dept.name.in(departmentSearchDto.getNameList()));
    }

    if (Objects.nonNull(departmentSearchDto.getOpd())) {
      builder.and(dept.opd.eq(departmentSearchDto.getOpd()));
    }
    if (Objects.nonNull(departmentSearchDto.getIpd())) {
      builder.and(dept.ipd.eq(departmentSearchDto.getIpd()));
    }

    if (Objects.nonNull(departmentSearchDto.getDental())) {
      builder.and(dept.dental.eq(departmentSearchDto.getDental()));
    }
    if (Objects.nonNull(departmentSearchDto.getEye())) {
      builder.and(dept.eye.eq(departmentSearchDto.getEye()));
    }

    if (Objects.nonNull(departmentSearchDto.getEmergency())) {
      builder.and(dept.emergency.eq(departmentSearchDto.getEmergency()));
    }

    if (Objects.nonNull(departmentSearchDto.getRadiology())) {
      builder.and(dept.radiology.eq(departmentSearchDto.getRadiology()));
    }
    if (Objects.nonNull(departmentSearchDto.getPathology())) {
      builder.and(dept.pathology.eq(departmentSearchDto.getPathology()));
    }
    if (Objects.nonNull(departmentSearchDto.getLaboratory())) {
      builder.and(dept.laboratory.eq(departmentSearchDto.getLaboratory()));
    }
    if (Objects.nonNull(departmentSearchDto.getBloodBank())) {
      builder.and(dept.bloodBank.eq(departmentSearchDto.getBloodBank()));
    }
    if (Objects.nonNull(departmentSearchDto.getOt())) {
      builder.and(dept.ot.eq(departmentSearchDto.getOt()));
    }
    if (Objects.nonNull(departmentSearchDto.getIcu())) {
      builder.and(dept.icu.eq(departmentSearchDto.getIcu()));
    }

    if (Objects.nonNull(departmentSearchDto.getGynecology())) {
      builder.and(dept.gynecology.eq(departmentSearchDto.getGynecology()));
    }
    if (Objects.nonNull(departmentSearchDto.getTelemedicine())) {
      builder.and(dept.telemedicine.eq(departmentSearchDto.getTelemedicine()));
    }
    if (Objects.nonNull(departmentSearchDto.getOther())) {
      builder.and(dept.other.eq(departmentSearchDto.getOther()));
    }


    if (Objects.nonNull(departmentSearchDto.getOpdOr())) {
      builder.or(dept.opd.eq(departmentSearchDto.getOpdOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getIpdOr())) {
      builder.or(dept.ipd.eq(departmentSearchDto.getIpdOr()));
    }

    if (Objects.nonNull(departmentSearchDto.getDentalOr())) {
      builder.or(dept.dental.eq(departmentSearchDto.getDentalOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getEyeOr())) {
      builder.or(dept.eye.eq(departmentSearchDto.getEyeOr()));
    }

    if (Objects.nonNull(departmentSearchDto.getEmergencyOr())) {
      builder.or(dept.emergency.eq(departmentSearchDto.getEmergencyOr()));
    }

    if (Objects.nonNull(departmentSearchDto.getRadiologyOr())) {
      builder.or(dept.radiology.eq(departmentSearchDto.getRadiologyOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getPathologyOr())) {
      builder.or(dept.pathology.eq(departmentSearchDto.getPathologyOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getLaboratoryOr())) {
      builder.or(dept.laboratory.eq(departmentSearchDto.getLaboratoryOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getBloodBankOr())) {
      builder.or(dept.bloodBank.eq(departmentSearchDto.getBloodBankOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getOtOr())) {
      builder.or(dept.ot.eq(departmentSearchDto.getOtOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getIcuOr())) {
      builder.or(dept.icu.eq(departmentSearchDto.getIcuOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getGynecologyOr())) {
      builder.or(dept.gynecology.eq(departmentSearchDto.getGynecologyOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getTelemedicineOr())) {
      builder.or(dept.telemedicine.eq(departmentSearchDto.getTelemedicineOr()));
    }
    if (Objects.nonNull(departmentSearchDto.getOtherOr())) {
      builder.or(dept.other.eq(departmentSearchDto.getOtherOr()));
    }

    if (Objects.nonNull(departmentSearchDto.getDefaultFlag())) {
      builder.and(dept.defaultFlag.eq(departmentSearchDto.getDefaultFlag()));
    }

    if (StringUtils.isNotBlank(searchTerm)) {
      builder.or(dept.name.containsIgnoreCase(searchTerm));
      builder.or(dept.departmentHead.containsIgnoreCase(searchTerm));
    }

    if (Objects.nonNull(departmentSearchDto.getEnabled())) {
      builder.and(dept.enabled.eq(departmentSearchDto.getEnabled()));
    }

    if (!CollectionUtils.isEmpty(departmentSearchDto.getDepartmentIdList())) {
      builder.and(dept.id.in(departmentSearchDto.getDepartmentIdList()));
    }

    if (Objects.nonNull(departmentSearchDto.getOnlyLaboratory())) {
      builder.or(dept.laboratory.eq(departmentSearchDto.getOnlyLaboratory()));
      builder.or(dept.pathology.eq(departmentSearchDto.getOnlyLaboratory()));
      builder.or(dept.bloodBank.eq(departmentSearchDto.getOnlyLaboratory()));
    }

    if(Objects.nonNull(departmentSearchDto.getNameContain())){
      builder.and(dept.name.containsIgnoreCase(departmentSearchDto.getNameContain()));
    }
    return builder;
  }
}
