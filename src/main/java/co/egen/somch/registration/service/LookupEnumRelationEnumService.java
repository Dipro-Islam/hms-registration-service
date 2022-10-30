package co.egen.somch.registration.service;


import co.egen.somch.common.dto.LookupEnumRelationEnumDto;
import co.egen.somch.common.dto.registration_service.LookupEnumDto;
import co.egen.somch.common.enums.LookupEnumRelationEnum;
import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LookupEnumRelationEnumService {

  public List<LookupEnumRelationEnumDto> search() {
    return LookupEnumRelationEnum.getEnumValueList()
      .parallelStream()
      .map(e -> new LookupEnumRelationEnumDto()
        .setLookupEnumKeyRelationEnumKey(e)
        .setLookupEnumKeyRelationEnumValue(e.getValue())
        .setLookupEnumKeyRelationEnumDescription(e.getDescription())
        .setModuleEnumKey1(e.getModule1())
        .setLookupEnumKey1(e.getLookupEnumKey1())
        .setModule2Key(e.getModule2())
        .setLookupEnumKey2(e.getLookupEnumKey2())
      )
      .collect(Collectors.toList());
  }

}
