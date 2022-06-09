package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

public class DepartmentPredicateService {

    private final static QDepartment dept = QDepartment.department;

    public static Predicate departmentSearch(DepartmentSearchDto departmentSearchDto) {

        String searchTerm = departmentSearchDto.getSearchTerm();

        BooleanBuilder builder = new BooleanBuilder();
        if (StringUtils.isNotBlank(searchTerm)) {
            builder.or(dept.name.containsIgnoreCase(searchTerm));
            builder.or(dept.departmentHead.containsIgnoreCase(searchTerm));
        }
        if (! CollectionUtils.isEmpty(departmentSearchDto.getDepartmentIdList()) ) {
            builder.and(dept.id.in(departmentSearchDto.getDepartmentIdList()));
        }
        builder.and(dept.enabled.eq(true));
        return builder;
    }
}
