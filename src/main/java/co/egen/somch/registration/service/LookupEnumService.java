package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.LookupEnumDto;
import co.egen.somch.common.enums.registration_service.LookupEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LookupEnumService {

  public List<LookupEnumDto> getAllLookupEnum() {
    return LookupEnum.getEnumListWithKeyAndValueAndParentKey().stream()
      .map(le -> new LookupEnumDto()
        .setLookupKey(le.getValue0())
        .setLookupName(le.getValue1())
        .setParentKey(le.getValue2())
      )
      .collect(Collectors.toList());
  }

}
