package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.LookupDetailRelationDto;
import co.egen.somch.common.dto.LookupEnumRelationEnumDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.LookupDetailRelationSearchDto;
import co.egen.somch.registration.service.LookupDetailRelationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail-relation")
@RequiredArgsConstructor
@Slf4j
public class LookupDetailRelationController {
  private final ApiResponseEntityFactory responseFactory;
  private final LookupDetailRelationService lookupDetailRelationService;

  @ExceptionHandler
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public void handle(HttpMessageNotReadableException e) {
    e.printStackTrace();
  }

  @PostMapping()
  public ResponseEntity<ApiResponse<LookupDetailRelationDto>> save(
    @RequestBody LookupDetailRelationDto lookupDetailRelationDto) {
    try {
      return responseFactory.saveResponse( "Lookup detail relation save success",
        lookupDetailRelationService.save(lookupDetailRelationDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in LookupDetailRelationController::saveLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<LookupDetailRelationDto>> update(
    @RequestBody LookupDetailRelationDto typeEnumKeyOrLookupDetailRelationDto) {
    try {
      return responseFactory.updateResponse("Lookup detail relation updated successfully",
        lookupDetailRelationService.update(typeEnumKeyOrLookupDetailRelationDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetailRelationController::updateLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> disable(@PathVariable("id") String id) {
    try {
      lookupDetailRelationService.disable(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetailRelationController::deleteLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<LookupDetailRelationDto>>> search(
    @RequestBody LookupDetailRelationSearchDto lookupDetailRelationSearchDto) {
    try {
      if (Objects.nonNull(lookupDetailRelationSearchDto.getPage())) {
        return responseFactory.getResponse(
          lookupDetailRelationService.search(lookupDetailRelationSearchDto));
      }
      throw new RuntimeException("no page number error");
    } catch (Exception e) {
      log.error("Error in LookupDetailRelationController::searchLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/lookup-enum-relation-enum-dto")
  public ResponseEntity<ApiResponse<List<LookupEnumRelationEnumDto>>> getEnumList() {
    try {
      return responseFactory.getResponse(lookupDetailRelationService.getLookupEnumRelationEnumDtoList());
    } catch (Exception e) {
      log.error("Error in LookupDetailRelationController::getEnumList {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
