package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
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
        if (StringUtils.isNotBlank(searchTerm)) {
            builder.or(dept.name.containsIgnoreCase(searchTerm));
            builder.or(dept.departmentHead.containsIgnoreCase(searchTerm));
        }
        if (!CollectionUtils.isEmpty(departmentSearchDto.getDepartmentIdList()) ) {
            builder.and(dept.id.in(departmentSearchDto.getDepartmentIdList()));
        }
      if (Objects.nonNull(departmentSearchDto.getClinical())) {
        builder.and(dept.clinical.eq(departmentSearchDto.getClinical()));
      }
      if (Objects.nonNull(departmentSearchDto.getDental())) {
        builder.and(dept.dental.eq(departmentSearchDto.getDental()));
      }
      if (Objects.nonNull(departmentSearchDto.getMedical())) {
        builder.and(dept.medical.eq(departmentSearchDto.getMedical()));
      }
      if (Objects.nonNull(departmentSearchDto.getIpd())) {
        builder.and(dept.ipd.eq(departmentSearchDto.getIpd()));
      }
      if (Objects.nonNull(departmentSearchDto.getPathology())) {
        builder.and(dept.pathology.eq(departmentSearchDto.getPathology()));
      }
      if (Objects.nonNull(departmentSearchDto.getRadiology())) {
        builder.and(dept.radiology.eq(departmentSearchDto.getRadiology()));
      }
      if (Objects.nonNull(departmentSearchDto.getDefaultInd())) {
        builder.and(dept.defaultInd.eq(departmentSearchDto.getDefaultInd()));
      }
      if (Objects.nonNull(departmentSearchDto.getCashPoint())) {
        builder.and(dept.cashPoint.eq(departmentSearchDto.getCashPoint()));
      }
      if (Objects.nonNull(departmentSearchDto.getEye())) {
        builder.and(dept.eye.eq(departmentSearchDto.getEye()));
      }
      if (Objects.nonNull(departmentSearchDto.getDispensary())) {
        builder.and(dept.dispensary.eq(departmentSearchDto.getDispensary()));
      }
      if (Objects.nonNull(departmentSearchDto.getCentralStore())) {
        builder.and(dept.centralStore.eq(departmentSearchDto.getCentralStore()));
      }
      if (Objects.nonNull(departmentSearchDto.getPrescriptionStore())) {
        builder.and(dept.prescriptionStore.eq(departmentSearchDto.getPrescriptionStore()));
      }
      if (Objects.nonNull(departmentSearchDto.getRequisitionTo())) {
        builder.and(dept.requisitionTo.eq(departmentSearchDto.getRequisitionTo()));
      }
        builder.and(dept.enabled.eq(true));
        return builder;
    }
}
