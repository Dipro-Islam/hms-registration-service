package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import co.egen.somch.common.utill.ReportUtil;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.dto.report.EmployeeRoasterReportDto;
import co.egen.somch.registration.dto.report.EmployeeRoasterReportWithCategoryWardDto;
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

import static co.egen.somch.common.utill.NumberUtil.getBanglaDate;

@Service
@RequiredArgsConstructor
public class EmployeeRosterReportService {

  private final ReportResourceService reportResourceService;
  private final EmployeeRoasterQueryService employeeRoasterQueryService;

  public ResponseEntity<?> employeeRoasterReportWithWard(EmployeeRoasterSearchDto searchDto) throws JRException {

    List<EmployeeRoasterReportDto> employeeRoasterReportDtoList = employeeRoasterQueryService.searchListWithWard(searchDto).stream()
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
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("wardName", searchDto.getWardName());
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

    List<EmployeeRoasterReportDto> employeeRoasterReportDtoList = employeeRoasterQueryService.searchListWithoutWard(searchDto).stream()
      .map(EmployeeRoasterTransform::toEmployeeRoasterReportDto)
      .collect(Collectors.toList());

    Map<HrShiftEnum, List<EmployeeRoasterReportDto>> groupByShiftEnumKeyMap = employeeRoasterReportDtoList.stream()
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getHrShiftEnumKey));

    Map<String, List<EmployeeRoasterReportDto>> groupByWardMap = employeeRoasterReportDtoList.stream()
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardId));
    Map<String, String> numberOfDesignationMapWithWard = processEmployeeRoasterReportNumberOfDesignatedPersonDto(groupByWardMap);

    Map<String, List<EmployeeRoasterReportDto>> groupByWorkingAreaMap = employeeRoasterReportDtoList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWorkingAreaId()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaId));
    Map<String, String> numberOfDesignationMapWithWorkingArea = processEmployeeRoasterReportNumberOfDesignatedPersonDto(groupByWorkingAreaMap);

    List<EmployeeRoasterReportDto> sortedMorningShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.MORNING) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.MORNING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedMorningShiftMapWithWard = sortedMorningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));
    List<EmployeeRoasterReportWithCategoryWardDto> morningWardResultList = processEmployeeRoasterReportMorningDto(sortedMorningShiftMapWithWard, numberOfDesignationMapWithWard);

    Map<String, List<EmployeeRoasterReportDto>> sortedMorningShiftMapWithWorkingArea = sortedMorningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));
    List<EmployeeRoasterReportWithCategoryWardDto> morningWorkingAreaResultList = processEmployeeRoasterReportMorningDto(sortedMorningShiftMapWithWorkingArea, numberOfDesignationMapWithWorkingArea);

    List<EmployeeRoasterReportDto> sortedEveningShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.EVENING) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.EVENING).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedEveningShiftMapWithWard = sortedEveningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));
    List<EmployeeRoasterReportWithCategoryWardDto> eveningWardResultList = processEmployeeRoasterReportEveningDto(sortedEveningShiftMapWithWard, numberOfDesignationMapWithWard);

    Map<String, List<EmployeeRoasterReportDto>> sortedEveningShiftMapWithWorkingArea = sortedEveningShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));
    List<EmployeeRoasterReportWithCategoryWardDto> eveningWorkingAreaResultList = processEmployeeRoasterReportEveningDto(sortedEveningShiftMapWithWorkingArea, numberOfDesignationMapWithWorkingArea);

    List<EmployeeRoasterReportDto> sortedNightShiftList = groupByShiftEnumKeyMap.containsKey(HrShiftEnum.NIGHT) ?
      groupByShiftEnumKeyMap.get(HrShiftEnum.NIGHT).stream().filter(distinctByKey(EmployeeRoasterReportDto::getEmployeeId))
        .sorted(Comparator.comparing(EmployeeRoasterReportDto::getEmployeeName)).collect(Collectors.toList())
      : List.of();

    Map<String, List<EmployeeRoasterReportDto>> sortedNightShiftMapWithWard = sortedNightShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.nonNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWardName));
    List<EmployeeRoasterReportWithCategoryWardDto> nightWardResultList = processEmployeeRoasterReportNightDto(sortedNightShiftMapWithWard, numberOfDesignationMapWithWard);

    Map<String, List<EmployeeRoasterReportDto>> sortedNightShiftMapWithWorkingArea = sortedNightShiftList.stream()
      .filter(employeeRoasterReportDto -> Objects.isNull(employeeRoasterReportDto.getWardName()))
      .collect(Collectors.groupingBy(EmployeeRoasterReportDto::getWorkingAreaName));
    List<EmployeeRoasterReportWithCategoryWardDto> nightWorkingAreaResultList = processEmployeeRoasterReportNightDto(sortedNightShiftMapWithWorkingArea, numberOfDesignationMapWithWorkingArea);

    List<EmployeeRoasterReportWithCategoryWardDto> employeeRoasterReportWithCategoryWardDtoList = Stream.of(morningWardResultList, eveningWardResultList, nightWardResultList,
        morningWorkingAreaResultList, eveningWorkingAreaResultList, nightWorkingAreaResultList)
      .flatMap(Collection::stream)
      .collect(Collectors.toList());

    var params = new HashMap<String, Object>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("fromDate", getBanglaDate(reportResourceService.formatDate(searchDto.getFromDate())));
    params.put("toDate", getBanglaDate(reportResourceService.formatDate(searchDto.getToDate())));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(employeeRoasterReportWithCategoryWardDtoList));

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/employeeRoasterReportV2.jrxml");

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
      CollectionUtils.isNotEmpty(employeeRoasterReportWithCategoryWardDtoList) ?
        new JRBeanCollectionDataSource(employeeRoasterReportWithCategoryWardDtoList) : new JREmptyDataSource());

    return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
      .body(JasperExportManager.exportReportToPdf(jasperPrint));
  }

  private List<EmployeeRoasterReportWithCategoryWardDto> processEmployeeRoasterReportMorningDto(Map<String, List<EmployeeRoasterReportDto>> map, Map<String, String> numberOfDesignationMap) {
    return map.keySet().stream().map(key -> {
      List<EmployeeRoasterReportDto> list = map.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

//          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
//            designationMap.put(dto.getDesignation(), 1);
//          } else {
//            Integer count = designationMap.get(dto.getDesignation());
//            designationMap.put(dto.getDesignation(), count + 1);
//          }
        }
      });

//      Set<String> designationKey = designationMap.keySet();
//
//      StringBuilder designationSb = new StringBuilder();
//      designationKey.stream().forEach(s -> {
//        designationSb.append(s).append(":").append(designationMap.get(s));
//      });

      return EmployeeRoasterReportWithCategoryWardDto.builder()
        .wardName(key)
        .employeeNameMorning(nameSb.toString())
        .numberOfPersonWithDesignation(numberOfDesignationMap.get(key))
        .build();
    }).collect(Collectors.toList());
  }

  private List<EmployeeRoasterReportWithCategoryWardDto> processEmployeeRoasterReportEveningDto(Map<String, List<EmployeeRoasterReportDto>> map, Map<String, String> numberOfDesignationMap) {
    return map.keySet().stream().map(key -> {
      List<EmployeeRoasterReportDto> list = map.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

//          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
//            designationMap.put(dto.getDesignation(), 1);
//          } else {
//            Integer count = designationMap.get(dto.getDesignation());
//            designationMap.put(dto.getDesignation(), count + 1);
//          }
        }
      });

//      Set<String> designationKey = designationMap.keySet();
//
//      StringBuilder designationSb = new StringBuilder();
//      designationKey.stream().forEach(s -> {
//        designationSb.append(s).append(":").append(designationMap.get(s));
//      });

      return EmployeeRoasterReportWithCategoryWardDto.builder()
        .wardName(key)
        .employeeNameEvening(nameSb.toString())
        .numberOfPersonWithDesignation(numberOfDesignationMap.get(key))
        .build();
    }).collect(Collectors.toList());
  }

  private List<EmployeeRoasterReportWithCategoryWardDto> processEmployeeRoasterReportNightDto(Map<String, List<EmployeeRoasterReportDto>> map, Map<String, String> numberOfDesignationMap) {
    return map.keySet().stream().map(key -> {
      List<EmployeeRoasterReportDto> list = map.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      StringBuilder nameSb = new StringBuilder();
      list.stream().forEach(dto -> {
        nameSb.append(dto.getEmployeeName());
        if (Objects.nonNull(dto.getMobileNumber())) {
          nameSb.append("(").append(dto.getMobileNumber()).append(")");
        }
        if (Objects.nonNull(dto.getDesignation())) {
          nameSb.append(dto.getDesignation());

//          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
//            designationMap.put(dto.getDesignation(), 1);
//          } else {
//            Integer count = designationMap.get(dto.getDesignation());
//            designationMap.put(dto.getDesignation(), count + 1);
//          }
        }
      });

//      Set<String> designationKey = designationMap.keySet();
//
//      StringBuilder designationSb = new StringBuilder();
//      designationKey.stream().forEach(s -> {
//        designationSb.append(s).append(":").append(designationMap.get(s));
//      });

      return EmployeeRoasterReportWithCategoryWardDto.builder()
        .wardName(key)
        .employeeNameNight(nameSb.toString())
        .numberOfPersonWithDesignation(numberOfDesignationMap.get(key))
        .build();
    }).collect(Collectors.toList());
  }

  private Map<String, String> processEmployeeRoasterReportNumberOfDesignatedPersonDto(Map<String, List<EmployeeRoasterReportDto>> map) {
    Map<String, String> resultMap = new HashMap<>();
    map.keySet().stream().forEach(key -> {
      List<EmployeeRoasterReportDto> list = map.get(key);
      Map<String, Integer> designationMap = new HashMap<>();
      list.stream().forEach(dto -> {

        if (Objects.nonNull(dto.getDesignation())) {
          if (Objects.isNull(designationMap.get(dto.getDesignation()))) {
            designationMap.put(dto.getDesignation(), 1);
          } else {
            Integer count = designationMap.get(dto.getDesignation());
            designationMap.put(dto.getDesignation(), count + 1);
          }
        }
      });

      Set<String> designationKey = designationMap.keySet();
      StringBuilder designationSb = new StringBuilder();
      designationKey.stream().forEach(s -> {
        designationSb.append(s).append(":").append(designationMap.get(s));
      });

      resultMap.put(key, designationSb.toString());
    });
    return resultMap;
  }
}
