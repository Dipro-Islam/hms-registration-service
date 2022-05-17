package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.entity.Department;

import java.util.Objects;

public class DepartmentTransformService {


    public static DepartmentDto mapDepartmentDto(Department department, DepartmentDto departmentDto) {
        return departmentDto
                .setId(department.getId())
                .setName(department.getName())
                .setDepartmentHead(department.getDepartmentHead())
                .setReportHeader(department.getReportHeader())
                .setDepartmentParentId(department.getDepartmentParentId())
//                .setDepartmentParent(
//                        Objects.nonNull(department.getDepartmentParent()) ?
//                                DepartmentTransformService.mapDepartmentDto(department.getDepartmentParent(), new DepartmentDto()) : null
//                )
                .setClinical(department.getClinical())
                .setDental(department.getDental())
                .setMedical(department.getMedical())
                .setIpd(department.getIpd())
                .setPathology(department.getPathology())
                .setRadiology(department.getRadiology())
                .setDefaultInd(department.getDefaultInd())
                .setCashPoint(department.getCashPoint())
                .setEye(department.getEye())
                .setDispensary(department.getDispensary())
                .setCentralStore(department.getCentralStore())
                .setPrescriptionStore(department.getPrescriptionStore())
                .setRequisitionTo(department.getRequisitionTo())
                .setIpd(department.getIpd())
                .setEnabled(department.getEnabled());
    }

    public static Department mapDepartment(Department department, DepartmentDto departmentDto) {
        return department
                .setId(departmentDto.getId())
                .setName(departmentDto.getName())
                .setClinical(departmentDto.getClinical() == null ? false : true)
                .setDental(departmentDto.getDental() == null ? false : true)
                .setMedical(departmentDto.getMedical() == null ? false : true)
                .setIpd(departmentDto.getIpd() == null ? false : true)
                .setPathology(departmentDto.getPathology() == null ? false : true)
                .setRadiology(departmentDto.getRadiology() == null ? false : true)
                .setDefaultInd(departmentDto.getDefaultInd() == null ? false : true)
                .setCashPoint(departmentDto.getCashPoint() == null ? false : true)
                .setEye(departmentDto.getEye() == null ? false : true)
                .setDispensary(departmentDto.getDispensary() == null ? false : true)
                .setCentralStore(departmentDto.getCentralStore() == null ? false : true)
                .setPrescriptionStore(departmentDto.getPrescriptionStore() == null ? false : true)
                .setRequisitionTo(departmentDto.getRequisitionTo() == null ? false : true)
                .setDepartmentHead(departmentDto.getDepartmentHead())
                .setReportHeader(departmentDto.getReportHeader())
                .setDepartmentParentId(departmentDto.getDepartmentParentId())
                .setDepartmentParent(Objects.nonNull(departmentDto.getDepartmentParent()) ?
                        DepartmentTransformService.mapDepartment(new Department(),departmentDto.getDepartmentParent()) : null);
    }
}
