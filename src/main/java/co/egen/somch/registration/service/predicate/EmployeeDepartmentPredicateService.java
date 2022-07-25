package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.entity.QEmployeeDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class EmployeeDepartmentPredicateService {
  private final static QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
  
  public static Predicate employeeDepartmentSearch(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    String searchTerm = employeeDepartmentSearchDto.getSearchTerm();
    
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchTerm)) {
      builder.or(ed.employeeId.eq(searchTerm));
      builder.or(ed.employee.fullName.containsIgnoreCase(searchTerm));
      builder.or(ed.employee.firstName.containsIgnoreCase(searchTerm));
      builder.or(ed.employee.lastName.containsIgnoreCase(searchTerm));
      builder.or(ed.employee.employeeId.containsIgnoreCase(searchTerm));
      builder.or(ed.departmentId.eq(searchTerm));
      builder.or(ed.department.name.containsIgnoreCase(searchTerm));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getClinical())) {
      builder.and(ed.department.clinical.eq(employeeDepartmentSearchDto.getClinical()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getDental())) {
      builder.and(ed.department.dental.eq(employeeDepartmentSearchDto.getDental()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getMedical())) {
      builder.and(ed.department.medical.eq(employeeDepartmentSearchDto.getMedical()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getIpd())) {
      builder.and(ed.department.ipd.eq(employeeDepartmentSearchDto.getIpd()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getPathology())) {
      builder.and(ed.department.pathology.eq(employeeDepartmentSearchDto.getPathology()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getRadiology())) {
      builder.and(ed.department.radiology.eq(employeeDepartmentSearchDto.getRadiology()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getDefaultInd())) {
      builder.and(ed.department.defaultInd.eq(employeeDepartmentSearchDto.getDefaultInd()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getCashPoint())) {
      builder.and(ed.department.cashPoint.eq(employeeDepartmentSearchDto.getCashPoint()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getEye())) {
      builder.and(ed.department.eye.eq(employeeDepartmentSearchDto.getEye()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getDispensary())) {
      builder.and(ed.department.dispensary.eq(employeeDepartmentSearchDto.getDispensary()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getCentralStore())) {
      builder.and(ed.department.centralStore.eq(employeeDepartmentSearchDto.getCentralStore()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getPrescriptionStore())) {
      builder.and(ed.department.prescriptionStore.eq(employeeDepartmentSearchDto.getPrescriptionStore()));
    }
    if (!Objects.isNull(employeeDepartmentSearchDto.getRequisitionTo())) {
      builder.and(ed.department.requisitionTo.eq(employeeDepartmentSearchDto.getRequisitionTo()));
    }
    
    builder.and(ed.enabled.eq(true));
    return builder;
  }
}
