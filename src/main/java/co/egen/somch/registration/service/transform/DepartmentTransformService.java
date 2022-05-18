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
                .setClinical(departmentDto.getClinical())
                .setDental(departmentDto.getDental())
                .setMedical(departmentDto.getMedical())
                .setIpd(departmentDto.getIpd())
                .setPathology(departmentDto.getPathology())
                .setRadiology(departmentDto.getRadiology())
                .setDefaultInd(departmentDto.getDefaultInd())
                .setCashPoint(departmentDto.getCashPoint())
                .setEye(departmentDto.getEye())
                .setDispensary(departmentDto.getDispensary())
                .setCentralStore(departmentDto.getCentralStore())
                .setPrescriptionStore(departmentDto.getPrescriptionStore())
                .setRequisitionTo(departmentDto.getRequisitionTo())
                .setDepartmentHead(departmentDto.getDepartmentHead())
                .setReportHeader(departmentDto.getReportHeader())
                .setDepartmentParent(Objects.nonNull(departmentDto.getDepartmentParentId()) ? new Department(departmentDto.getDepartmentParentId()) : null);
    }
}
