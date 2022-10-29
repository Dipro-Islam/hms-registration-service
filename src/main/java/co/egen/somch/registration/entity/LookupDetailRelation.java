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
@Table(name = "Lookup_Detail_Relation")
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

  @Column( nullable = false)
  @Enumerated(EnumType.STRING)
  private LookupEnumRelationEnum lookupEnumRelationEnumKey;

  @Column( nullable = false)
  @Enumerated(EnumType.STRING)
  private ModuleEnum moduleEnumKey1;

  @Column( nullable = false)
  private String lookupEnumKey1;

  @Column
  private String lookupEnumValue1;

  @Column(nullable = false)
  private String lookupDetailId1;

  @Column
  private String lookupDetailName1;


  @Column( nullable = false)
  @Enumerated(EnumType.STRING)
  private ModuleEnum moduleEnumKey2;

  @Column(nullable = false)
  private String lookupEnumKey2;

  @Column
  private String lookupEnumValue2;

  @Column(nullable = false)
  private String lookupDetailId2;

  @Column
  private String lookupDetailName2;

}
