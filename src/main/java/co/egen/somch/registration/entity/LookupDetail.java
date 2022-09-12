package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.common.enums.registration_service.StatusEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "reg_lookup_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LookupDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_reg_lookup_detail_parent_id"))
  private LookupDetail parentLookupDetail;

  @Column(name = "parent_id", insertable = false, updatable = false)
  private String parentId;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "lookup_enum_key")
  @Enumerated(EnumType.STRING)
  private LookupEnum lookupEnumKey;

  @Column(name = "lookup_enum_value")
  private String lookupEnumValue;

  @Column(name = "lookup_status_key")
  @Enumerated(EnumType.STRING)
  private StatusEnum statusEnumKey;

  @Column(name = "lookup_status_value")
  private String statusEnumValue;

  @OneToMany(mappedBy = "lookupDetailOne", fetch = FetchType.LAZY)
  private List<LookupDetailRelation> lookupDetailRelationListOne;

  @OneToMany(mappedBy = "lookupDetailMany", fetch = FetchType.LAZY)
  private List<LookupDetailRelation> lookupDetailRelationListMany;

  @OneToMany(mappedBy = "lookupDetail", fetch = FetchType.LAZY)
  private List<AppointmentQueueDisplayRoom> appointmentQueueDisplayRoomList;

  public LookupDetail(String id) {
    this.id = id;
  }
}
