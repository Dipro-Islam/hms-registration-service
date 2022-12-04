package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.controller.response_dto.LookupDetailByLookupEnumResponse;
import co.egen.somch.registration.service.LookupDetailService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class LookupDetailController {
    
    private final LookupDetailService lookupDetailService;
    private final ApiResponseEntityFactory responseFactory;
    
    @PostMapping()
    public ResponseEntity<ApiResponse<LookupDetailDto>> save(@RequestBody LookupDetailDto lookupDetailDto) {
        try {
            return responseFactory.saveResponse(
                "Lookup detail save success",
                lookupDetailService.save(lookupDetailDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PutMapping()
    public ResponseEntity<ApiResponse<LookupDetailDto>> update(
        @RequestParam("id") String id, @RequestBody LookupDetailDto lookupDetailDto) {
        try {
            lookupDetailService.update(id, lookupDetailDto);
            return responseFactory.updateResponse("Lookup detail updated successfully");
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @DeleteMapping()
    public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
        try {
            lookupDetailService.disable(id);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/byEnumKeyList")
    public ResponseEntity<ApiResponse<List<LookupDetailByLookupEnumResponse<LookupDetailDto>>>>
    searchLookupDetailByEnumKeyList( @RequestBody LookupDetailSearchDto lookupDetailSearchDto) {
        try {
            return responseFactory.getResponse(
              lookupDetailService.getAllLookupDetailPageByEnumKeyList(lookupDetailSearchDto));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/patient/byEnumKeyList")
    public ResponseEntity<ApiResponse<List<LookupDetailByLookupEnumResponse<LookupDetailDto>>>>
    searchLookupDetailByEnumKeyListForPatient( @RequestBody LookupDetailSearchDto lookupDetailSearchDto) {
        try {
            return responseFactory.getResponse(
              lookupDetailService.getAllLookupDetailPageByEnumKeyList(lookupDetailSearchDto));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<LookupDetailDto>>> searchLookupDetailPage(
        @RequestBody LookupDetailSearchDto lookupDetailSearchDto) {
        try {
            if(Objects.nonNull(lookupDetailSearchDto.getPage())) {
                return responseFactory.getResponse(lookupDetailService.searchLookupDetail(lookupDetailSearchDto));
            } else {
                return responseFactory.getResponse(lookupDetailService.getAllLookupDetail(lookupDetailSearchDto));
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
