package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.LookupDetailRelationDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.LookupDetailRelationSearchDto;
import co.egen.somch.registration.service.LookupDetailRelationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail-relation")
@RequiredArgsConstructor
@Slf4j
public class LookupDetailRelationController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final LookupDetailRelationService lookupDetailRelationService;

  @PostMapping()
  public ResponseEntity<ApiResponse<LookupDetailRelationDto>> save(
    @RequestBody LookupDetailRelationDto lookupDetailRelationDto) {
      return responseFactory.saveResponse( "Lookup detail relation save success",
        lookupDetailRelationService.save(lookupDetailRelationDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<LookupDetailRelationDto>> update(
    @RequestBody LookupDetailRelationDto lookupDetailRelationDto) {
      return responseFactory.updateResponse("Lookup detail relation updated successfully",
        lookupDetailRelationService.update(lookupDetailRelationDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> disable(@RequestParam("id") String id) {
      lookupDetailRelationService.disable(id);
      return responseFactory.deleteResponse();
  }
    // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<LookupDetailRelationDto>>> search(
    @RequestBody LookupDetailRelationSearchDto lookupDetailRelationSearchDto) {
      if (Objects.nonNull(lookupDetailRelationSearchDto.getPage())) {
        return responseFactory.getResponse(
          lookupDetailRelationService.searchPage(lookupDetailRelationSearchDto));
      } else {
        return responseFactory.getResponse(lookupDetailRelationService.searchList(lookupDetailRelationSearchDto));
      }
  }


}
