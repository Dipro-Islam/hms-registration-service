package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.thymeleaf.util.StringUtils;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public class EmployeeDepartmentPredicateService {

  private static final QEmployee qEmployee = QEmployee.employee;
  private static final QDepartment qDepartment = QDepartment.department;
  private static final QEmployeeDepartment qEmployeeDepartment = QEmployeeDepartment.employeeDepartment;

	public static Predicate employeeWithDepartmentSearch (EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!StringUtils.isEmpty(employeeDepartmentSearchDto.getEmployeeId())) {
			builder.and(qEmployee.id.eq(employeeDepartmentSearchDto.getEmployeeId()));
    }
		if (!StringUtils.isEmpty(employeeDepartmentSearchDto.getDepartmentId())) {
			builder.and(qDepartment.id.eq(employeeDepartmentSearchDto.getDepartmentId()));
    }
		if (Objects.nonNull(employeeDepartmentSearchDto.getEmployeeTypeEnumKey())) {
			builder.and(qEmployee.employeeTypeEnumKey.eq(employeeDepartmentSearchDto.getEmployeeTypeEnumKey()));
		}
		if (CollectionUtils.isNotEmpty(employeeDepartmentSearchDto.getEmployeeIdList())) {
		 	builder.and(qEmployeeDepartment.employeeId.in(employeeDepartmentSearchDto.getEmployeeIdList()));
		}

    builder.and(qDepartment.enabled.eq(true));
    builder.and(qEmployee.enabled.eq(true));
		return builder;
	}

}
