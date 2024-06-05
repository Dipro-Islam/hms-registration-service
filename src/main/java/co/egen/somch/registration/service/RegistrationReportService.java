package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.dto.report.EmployeeRoasterDetailReportDto;
import co.egen.somch.registration.dto.report.EmployeeRoasterReportDto;
import co.egen.somch.registration.entity.EmployeeRoaster;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRoaster;
import co.egen.somch.registration.entity.QHrShift;
import co.egen.somch.registration.enums.ReportResourceEnum;
import co.egen.somch.registration.service.common.ReportResourceService;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.util.*;

import static co.egen.somch.registration.service.predicate.EmployeeRoasterPredicateService.employeeRoasterPredicateSearch;

@Service
@RequiredArgsConstructor
public class RegistrationReportService {
  private final ReportResourceService reportResourceService;
  private final EntityManager entityManager;

  public ResponseEntity<?> employeeRoasterReport(EmployeeRoasterSearchDto searchDto) throws JRException {
    Predicate predicate = employeeRoasterPredicateSearch(searchDto);
    final QEmployeeRoaster qEmployeeRoaster = QEmployeeRoaster.employeeRoaster;
    final QEmployee qEmployee = QEmployee.employee;
    final QHrShift qHrShift = QHrShift.hrShift;
    final JPAQuery<EmployeeRoaster> query = new JPAQuery<>(entityManager);

    List<Tuple> tupleList = query.from(qEmployeeRoaster)
            .innerJoin(qEmployeeRoaster.employee, qEmployee)
            .innerJoin(qEmployeeRoaster.hrShift, qHrShift)
            .where(predicate)
            .groupBy(qEmployeeRoaster.wardId, qHrShift.id)
            .orderBy(qEmployeeRoaster.roasterDate.asc())
            .select(qEmployeeRoaster.wardId, qEmployeeRoaster.wardName, qHrShift.id, qHrShift.hrShiftEnumKey, qHrShift.hrShiftEnumValue,
                    qHrShift.fromTime, qHrShift.toTime, qEmployeeRoaster.employeeName, qEmployeeRoaster.designation, qEmployee.contactNumber)
            .fetch();

    List<EmployeeRoasterReportDto> employeeRoasterReportDtoListForMorning = new ArrayList<>();
    List<EmployeeRoasterReportDto> employeeRoasterReportDtoListForEvening = new ArrayList<>();
    List<EmployeeRoasterReportDto> employeeRoasterReportDtoListForNight = new ArrayList<>();

    Map<String, EmployeeRoasterReportDto> employeeRoasterReportDtoMap = new HashMap<>();
    tupleList.stream()
            .forEach(tuple -> {
              if (Objects.isNull(employeeRoasterReportDtoMap.get(tuple.get(qEmployeeRoaster.wardId) + tuple.get(qHrShift.id)))) {
                EmployeeRoasterReportDto employeeRoasterReportDto = EmployeeRoasterReportDto.builder()
                        .wardName(tuple.get(qEmployeeRoaster.wardName))
                        .fromTimeFormat(tuple.get(qHrShift.fromTime).toString())
                        .toTimeFormat(tuple.get(qHrShift.toTime).toString())
                        .hrShiftEnumKey(tuple.get(qHrShift.hrShiftEnumKey))
                        .HrShiftEnumValue(tuple.get(qHrShift.hrShiftEnumValue))
                        .build();

                EmployeeRoasterDetailReportDto employeeRoasterDetailReportDto = EmployeeRoasterDetailReportDto.builder()
                        .employeeName(tuple.get(qEmployeeRoaster.employeeName))
                        .designation(tuple.get(qEmployeeRoaster.designation))
                        .contactNumber(tuple.get(qEmployee.contactNumber))
                        .build();

                List<EmployeeRoasterDetailReportDto> employeeRoasterDetailReportDtoList = new ArrayList<>();
                employeeRoasterDetailReportDtoList.add(employeeRoasterDetailReportDto);
                employeeRoasterReportDto.setEmployeeRoasterDetailReportDtoList(employeeRoasterDetailReportDtoList);

                employeeRoasterReportDtoMap.put(tuple.get(qEmployeeRoaster.wardId) + tuple.get(qHrShift.id), employeeRoasterReportDto);
              } else {
                EmployeeRoasterReportDto employeeRoasterReportDto = employeeRoasterReportDtoMap.get(tuple.get(qEmployeeRoaster.wardId) + tuple.get(qHrShift.id));
                EmployeeRoasterDetailReportDto employeeRoasterDetailReportDto = new EmployeeRoasterDetailReportDto();
                employeeRoasterDetailReportDto.setEmployeeName(tuple.get(qEmployeeRoaster.employeeName));
                employeeRoasterDetailReportDto.setDesignation(tuple.get(qEmployeeRoaster.designation));
                employeeRoasterDetailReportDto.setContactNumber(tuple.get(qEmployee.contactNumber));
                employeeRoasterReportDto.getEmployeeRoasterDetailReportDtoList().add(employeeRoasterDetailReportDto);
              }
            });

    employeeRoasterReportDtoMap.values().forEach(employeeRoasterReportDto -> {
      if (employeeRoasterReportDto.getHrShiftEnumKey().equals(HrShiftEnum.MORNING)) {
        employeeRoasterReportDtoListForMorning.add(employeeRoasterReportDto);
      } else if (employeeRoasterReportDto.getHrShiftEnumKey().equals(HrShiftEnum.EVENING)) {
        employeeRoasterReportDtoListForEvening.add(employeeRoasterReportDto);
      } else if (employeeRoasterReportDto.getHrShiftEnumKey().equals(HrShiftEnum.NIGHT)) {
        employeeRoasterReportDtoListForNight.add(employeeRoasterReportDto);
      }
    });

    var params = new HashMap<String, Object>();

    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());

    params.put("startDate", reportResourceService.formatDate(searchDto.getFromDate()));
    params.put("endDate", reportResourceService.formatDate(searchDto.getToDate()));
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("employeeRoasterReportDtoListForMorning", employeeRoasterReportDtoListForMorning);
    params.put("employeeRoasterReportDtoListForEvening", employeeRoasterReportDtoListForEvening);
    params.put("employeeRoasterReportDtoListForNight", employeeRoasterReportDtoListForNight);

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/employee_roaster_report.jrxml");
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

    String fileName = UUID.randomUUID().toString().concat(".pdf");
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_PDF);
    headers.setContentDispositionFormData("filename", fileName);

    byte[] body = JasperExportManager.exportReportToPdf(jasperPrint);
    return ResponseEntity.status(HttpStatus.OK).headers(headers)
            .body(body);
  }
}
