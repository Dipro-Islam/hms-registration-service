package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.HrShiftDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.HrShiftSearchDto;
import co.egen.somch.registration.service.ShiftService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/shift", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ShiftController {
  private final ShiftService shiftService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<HrShiftDto>> save(@RequestBody HrShiftDto hrShiftDto) {
    return responseFactory.saveResponse(
            "Shift save successfully", shiftService.save(hrShiftDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<HrShiftDto>>> search(@RequestBody HrShiftSearchDto searchDto) {
    return responseFactory.getResponse(shiftService.search(searchDto));
  }
}
