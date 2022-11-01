package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.LookupEnumRelationEnum;
import co.egen.somch.common.enums.ModuleEnum;
import lombok.*;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LookupDetailRelationSearchDto extends SearchDto {

  private List<String> idList;

  private List<LookupEnumRelationEnum> lookupEnumRelationEnumKeyList;
  private List<ModuleEnum> moduleEnumKey1List;
  private List<String> lookupEnumKey1List;
  private List<String> lookupEnumValue1List;
  private List<String> lookupDetailId1List;
  private List<String> lookupDetailName1List;
  private List<ModuleEnum> moduleEnumKey2List;
  private List<String> lookupEnumKey2List;
  private List<String> lookupEnumValue2List;
  private List<String> lookupDetailId2List;
  private List<String> lookupDetailName2List;

  private String searchTerm;

}
