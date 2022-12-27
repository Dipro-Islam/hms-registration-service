package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.LookupEnumRelationEnum;
import co.egen.somch.common.enums.ModuleEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "lookup_detail_relation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class LookupDetailRelation extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "lookup_enum_relation_enum_key")
  @Enumerated(EnumType.STRING)
  private LookupEnumRelationEnum lookupEnumRelationEnumKey;

  @Column(name = "module_enum_key_1")
  @Enumerated(EnumType.STRING)
  private ModuleEnum moduleEnumKey1;

  @Column(name = "lookup_enum_key_1")
  private String lookupEnumKey1;

  @Column(name = "lookup_enum_value_1")
  private String lookupEnumValue1;

  @Column(name = "lookup_detail_id_1")
  private String lookupDetailId1;

  @Column(name = "lookup_detail_name_1")
  private String lookupDetailName1;


  @Column(name = "module_enum_key_2")
  @Enumerated(EnumType.STRING)
  private ModuleEnum moduleEnumKey2;

  @Column(name = "lookup_enum_key_2")
  private String lookupEnumKey2;

  @Column(name = "lookup_enum_value_2")
  private String lookupEnumValue2;

  @Column(name = "lookup_detail_id_2")
  private String lookupDetailId2;

  @Column(name = "lookup_detail_name_2")
  private String lookupDetailName2;

}
