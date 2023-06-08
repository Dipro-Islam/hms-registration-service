package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.LookupEnumRelationEnumDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.LookupEnumRelationEnumService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
@RequestMapping(path = "/lookup-enum-relation-enum")
@RequiredArgsConstructor
@Slf4j
public class LookupEnumRelationEnumController {

  private final LookupEnumRelationEnumService lookupEnumRelationEnumService;
  private final ApiResponseEntityFactory responseFactory;
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<List<LookupEnumRelationEnumDto>>> search() {
    try {
      return responseFactory.getResponse(lookupEnumRelationEnumService.search());
    } catch (Exception e) {
      log.error("Error in lookup enum {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
