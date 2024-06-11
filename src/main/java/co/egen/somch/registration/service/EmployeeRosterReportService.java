package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import co.egen.somch.common.utill.ReportUtil;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.dto.report.EmployeeRoasterReportDto;
import co.egen.somch.registration.enums.ReportResourceEnum;
import co.egen.somch.registration.service.common.ReportResourceService;
import co.egen.somch.registration.service.query.EmployeeRoasterQueryService;
import co.egen.somch.registration.service.transform.EmployeeRoasterTransform;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class EmployeeRosterReportService {

  private final ReportResourceService reportResourceService;
  private final EmployeeRoasterQueryService employeeRoasterQueryService;

  public ResponseEntity<?> employeeRoasterReportWithWard(EmployeeRoasterSearchDto searchDto) throws JRException {

    List<EmployeeRoasterReportDto> employeeRoasterReportDtoList = employeeRoasterQueryService.searchList(searchDto).stream()
      .map(EmployeeRoasterTransform::toEmployeeRoasterReportDto)
      .collect(Collectors.toList());

    Map<HrShiftEnum, List<EmployeeRoasterReportDto>> groupByShiftEnumKey = employeeRoasterReportDtoList.stream()
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getHrShiftEnumKey));

    List<EmployeeRoasterReportDto> sortedMornigShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.MORNING) ?
      groupByShiftEnumKey.get(HrShiftEnum.MORNING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    List<EmployeeRoasterReportDto> sortedEveningShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.EVENING) ?
      groupByShiftEnumKey.get(HrShiftEnum.EVENING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    List<EmployeeRoasterReportDto> sortedNightShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.NIGHT) ?
      groupByShiftEnumKey.get(HrShiftEnum.NIGHT).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    employeeRoasterReportDtoList = Stream.of(sortedMornigShiftList,sortedEveningShiftList,sortedNightShiftList)
      .flatMap(Collection::stream)
      .collect(Collectors.toList());

    var params = new HashMap<String, Object>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", reportResourceService.formatDate(searchDto.getFromDate()));
    params.put("toDate", reportResourceService.formatDate(searchDto.getToDate()));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(employeeRoasterReportDtoList));

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/employeeRoasterReportV1.jrxml");

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
      CollectionUtils.isNotEmpty(employeeRoasterReportDtoList) ?
        new JRBeanCollectionDataSource(employeeRoasterReportDtoList) : new JREmptyDataSource());

    return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
      .body(JasperExportManager.exportReportToPdf(jasperPrint));
  }

  public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
    Set<Object> seen = ConcurrentHashMap.newKeySet();
    return t -> seen.add(keyExtractor.apply(t));
  }

  public ResponseEntity<?> employeeRoasterReportWithoutWard(EmployeeRoasterSearchDto searchDto) throws JRException {

    List<EmployeeRoasterReportDto> employeeRoasterReportDtoList = employeeRoasterQueryService.searchList(searchDto).stream()
      .map(EmployeeRoasterTransform::toEmployeeRoasterReportDto)
      .collect(Collectors.toList());

    Map<HrShiftEnum, List<EmployeeRoasterReportDto>> groupByShiftEnumKey = employeeRoasterReportDtoList.stream()
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getHrShiftEnumKey));

    List<EmployeeRoasterReportDto> sortedMornigShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.MORNING) ?
      groupByShiftEnumKey.get(HrShiftEnum.MORNING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    List<EmployeeRoasterReportDto> sortedEveningShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.EVENING) ?
      groupByShiftEnumKey.get(HrShiftEnum.EVENING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    List<EmployeeRoasterReportDto> sortedNightShiftList = groupByShiftEnumKey.containsKey(HrShiftEnum.NIGHT) ?
      groupByShiftEnumKey.get(HrShiftEnum.NIGHT).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    employeeRoasterReportDtoList = Stream.of(sortedMornigShiftList,sortedEveningShiftList,sortedNightShiftList)
      .flatMap(Collection::stream)
      .collect(Collectors.toList());

    var params = new HashMap<String, Object>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", reportResourceService.formatDate(searchDto.getFromDate()));
    params.put("toDate", reportResourceService.formatDate(searchDto.getToDate()));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(employeeRoasterReportDtoList));

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/employeeRoasterReportV1.jrxml");

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
      CollectionUtils.isNotEmpty(employeeRoasterReportDtoList) ?
        new JRBeanCollectionDataSource(employeeRoasterReportDtoList) : new JREmptyDataSource());

    return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
      .body(JasperExportManager.exportReportToPdf(jasperPrint));
  }
}
