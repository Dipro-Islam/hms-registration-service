package co.egen.somch.registration.service.transform;


import co.egen.somch.common.dto.LookupDetailRelationDto;
import co.egen.somch.registration.entity.LookupDetailRelation;

public class LookupDetailRelationTransform {

  public static LookupDetailRelationDto toLookupDetailRelationDto( LookupDetailRelation lookupDetailIdRelation) {

    return new LookupDetailRelationDto()
      .setId(lookupDetailIdRelation.getId())
      .setLookupEnumRelationEnumKey(lookupDetailIdRelation.getLookupEnumRelationEnumKey())

      .setModuleEnumKey1(lookupDetailIdRelation.getModuleEnumKey1())
      .setLookupEnumKey1(lookupDetailIdRelation.getLookupEnumKey1())
      .setLookupEnumValue1(lookupDetailIdRelation.getLookupEnumValue1())
      .setLookupDetailId1(lookupDetailIdRelation.getLookupDetailId1())
      .setLookupDetailName1(lookupDetailIdRelation.getLookupDetailName1())

      .setModuleEnumKey2(lookupDetailIdRelation.getModuleEnumKey2())
      .setLookupEnumKey2(lookupDetailIdRelation.getLookupEnumKey2())
      .setLookupEnumValue2(lookupDetailIdRelation.getLookupEnumValue2())
      .setLookupDetailId2(lookupDetailIdRelation.getLookupDetailId2())
      .setLookupDetailName2(lookupDetailIdRelation.getLookupDetailName2())

      .setCreatedDate(lookupDetailIdRelation.getCreatedDate())
      .setLastModifiedDate(lookupDetailIdRelation.getLastModifiedDate())
      ;
  }

  public static LookupDetailRelation toLookupDetailRelation( LookupDetailRelationDto lookupDetailIdRelationDto) {

    return new LookupDetailRelation()
      .setId(lookupDetailIdRelationDto.getId())
      .setLookupEnumRelationEnumKey(lookupDetailIdRelationDto.getLookupEnumRelationEnumKey())

      .setModuleEnumKey1(lookupDetailIdRelationDto.getModuleEnumKey1())
      .setLookupEnumKey1(lookupDetailIdRelationDto.getLookupEnumKey1())
      .setLookupEnumValue1(lookupDetailIdRelationDto.getLookupEnumValue1())
      .setLookupDetailId1(lookupDetailIdRelationDto.getLookupDetailId1())
      .setLookupDetailName1(lookupDetailIdRelationDto.getLookupDetailName1())

      .setModuleEnumKey2(lookupDetailIdRelationDto.getModuleEnumKey2())
      .setLookupEnumKey2(lookupDetailIdRelationDto.getLookupEnumKey2())
      .setLookupEnumValue2(lookupDetailIdRelationDto.getLookupEnumValue2())
      .setLookupDetailId2(lookupDetailIdRelationDto.getLookupDetailId2())
      .setLookupDetailName2(lookupDetailIdRelationDto.getLookupDetailName2())

      //.setCreatedDate(lookupDetailIdRelationDto.getCreatedDate())
      //.setLastModifiedDate(lookupDetailIdRelationDto.getLastModifiedDate())
      ;
  }
}
