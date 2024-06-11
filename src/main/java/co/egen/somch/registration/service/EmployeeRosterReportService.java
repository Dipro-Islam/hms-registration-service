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

    employeeRoasterReportDtoList = Stream.of(sortedMornigShiftList, sortedEveningShiftList, sortedNightShiftList)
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

    Map<HrShiftEnum, List<EmployeeRoasterReportDto>> groupByShiftEnumKeyMap = employeeRoasterReportDtoList.stream()
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getHrShiftEnumKey));

    List<EmployeeRoasterReportDto> sortedMorningShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.MORNING) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.MORNING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedMorningShiftMapWithWard = sortedMorningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));

    Set<String> morningWardList = sortedMorningShiftMapWithWard.keySet();

    List<EmployeeRoasterReportDto> morningWardResultList = morningWardList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedMorningShiftMapWithWard.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    Map<String, List<EmployeeRoasterReportDto>> sortedMorningShiftMapWithWorkingArea = sortedMorningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));

    Set<String> morningWorkingAreaList = sortedMorningShiftMapWithWorkingArea.keySet();

    List<EmployeeRoasterReportDto> morningWorkingAreaResultList = morningWorkingAreaList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedMorningShiftMapWithWorkingArea.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    List<EmployeeRoasterReportDto> sortedEveningShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.EVENING) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.EVENING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedEveningShiftMapWithWard = sortedEveningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));

    Set<String> eveningWardList = sortedEveningShiftMapWithWard.keySet();
    List<EmployeeRoasterReportDto> eveningWardResultList = eveningWardList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedEveningShiftMapWithWard.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    Map<String, List<EmployeeRoasterReportDto>> sortedEveningShiftMapWithWorkingArea = sortedEveningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));

    Set<String> eveningWorkingAreaList = sortedEveningShiftMapWithWorkingArea.keySet();
    List<EmployeeRoasterReportDto> eveningWorkingAreaResultList = eveningWorkingAreaList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedEveningShiftMapWithWorkingArea.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    List<EmployeeRoasterReportDto> sortedNightShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.NIGHT) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.NIGHT).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedNightShiftMapWithWard = sortedNightShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));

    Set<String> nightWardList = sortedNightShiftMapWithWard.keySet();
    List<EmployeeRoasterReportDto> nightWardResultList = nightWardList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedNightShiftMapWithWard.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    Map<String, List<EmployeeRoasterReportDto>> sortedNightShiftMapWithWorkingArea = sortedNightShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));

    Set<String> nightWorkingAreaList = sortedNightShiftMapWithWorkingArea.keySet();
    List<EmployeeRoasterReportDto> nightWorkingAreaResultList = nightWorkingAreaList.stream().map(key -> {
      List<EmployeeRoasterReportDto> list = sortedNightShiftMapWithWorkingArea.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count++);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();

      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      return EmployeeRoasterReportDto.builder()
        .wardName(key)
        .employeeName(nameSb.toString())
        .numberOfPersonWithDesignation(designationSb.toString())
        .build();
    }).collect(Collectors.toList());

    employeeRoasterReportDtoList = Stream.of(morningWardResultList, eveningWardResultList, nightWardResultList,
        morningWorkingAreaResultList, eveningWorkingAreaResultList, nightWorkingAreaResultList)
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
