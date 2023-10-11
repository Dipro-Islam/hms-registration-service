package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.EmployeeDepartment;

import javax.persistence.Column;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DepartmentTransformService {


    public static DepartmentDto toDepartmentDto(Department department) {

        return new DepartmentDto()
          .setId(department.getId())
          .setName(department.getName())
          .setReportHeader(department.getReportHeader())
          .setDepartmentHead(department.getDepartmentHead())

          .setOpd(department.getOpd())
          .setIpd(department.getIpd())
          .setDental(department.getDental())
          .setEye(department.getEye())
          .setEmergency(department.getEmergency())
          .setTherapy(department.getTherapy())

          .setRadiology(department.getRadiology())
          .setPathology(department.getPathology())
          .setLaboratory(department.getLaboratory())
          .setBloodBank(department.getBloodBank())

          .setOt(department.getOt())
          .setIcu(department.getIcu())

          .setGynecology(department.getGynecology())
          .setTelemedicine(department.getTelemedicine())
          .setOther(department.getOther())

          .setDefaultFlag(department.getDefaultFlag())
          .setEnabled(department.getEnabled());
    }

    public static Department toDepartment(DepartmentDto departmentDto) {
        var department = Department.builder()
          .id(departmentDto.getId())
          .name(departmentDto.getName())
          .reportHeader(departmentDto.getReportHeader())
          .departmentHead(departmentDto.getDepartmentHead())

          .opd(departmentDto.getOpd())
          .ipd(departmentDto.getIpd())
          .dental(departmentDto.getDental())
          .eye(departmentDto.getEye())
          .emergency(departmentDto.getEmergency())
          .therapy(departmentDto.getTherapy())

          .radiology(departmentDto.getRadiology())
          .pathology(departmentDto.getPathology())
          .laboratory(departmentDto.getLaboratory())
          .bloodBank(departmentDto.getBloodBank())

          .ot(departmentDto.getOt())
          .icu(departmentDto.getIcu())

          .gynecology(departmentDto.getGynecology())
          .telemedicine(departmentDto.getTelemedicine())
          .other(departmentDto.getOther())

          .defaultFlag(departmentDto.getDefaultFlag())
          .build() ;
        department.setEnabled(departmentDto.getEnabled());
        return department;
    }


    public static List<DepartmentDto> toDepartmentDtoList(List<Department> departmentList) {
        return departmentList.parallelStream().map(DepartmentTransformService::toDepartmentDto).collect(Collectors.toList());
    }

    public static List<Department> toDepartmentList(List<DepartmentDto> departmentDtoList) {
        return departmentDtoList.parallelStream().map(DepartmentTransformService::toDepartment).collect(Collectors.toList());
    }

    public static List<String> toDepartmentIdList(List<EmployeeDepartment> list) {
        return list.stream().map(itm-> itm.getDepartmentId())
            .collect(Collectors.toList());
    }




}
