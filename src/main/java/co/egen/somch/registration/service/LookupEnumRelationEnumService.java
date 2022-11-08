package co.egen.somch.registration.service;


import co.egen.somch.common.dto.LookupEnumRelationEnumDto;
import co.egen.somch.common.enums.LookupEnumRelationEnum;
import org.springframework.stereotype.Service;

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
        .setModuleEnumKey2(e.getModule2())
        .setLookupEnumKey2(e.getLookupEnumKey2())
      )
      .collect(Collectors.toList());
  }

}
