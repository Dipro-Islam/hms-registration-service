package co.egen.somch.registration.controller;

import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.service.EmployeeRosterReportService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/registration-report")
@Slf4j
@AllArgsConstructor
public class RegistrationReportController {

  private EmployeeRosterReportService employeeRosterReportService;

  @PostMapping(path = "/employee-roaster", produces = {MediaType.APPLICATION_PDF_VALUE, MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<?> employeeRoasterReport(@RequestBody EmployeeRoasterSearchDto searchDto) throws Exception {
    if (Objects.nonNull(searchDto.getWardId())) {
      return employeeRosterReportService.employeeRoasterReportWithWard(searchDto);
    }
    return employeeRosterReportService.employeeRoasterReportWithoutWard(searchDto);
  }
}
