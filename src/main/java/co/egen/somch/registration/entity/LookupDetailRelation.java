package co.egen.somch.registration.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_lookup_detail_relation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LookupDetailRelation extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "lookup_detail_id_one", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_lookup_detail_relation_lookup_detail_id_one"))
  private LookupDetail lookupDetailOne;

  @Column(name = "lookup_detail_id_one", insertable = false, updatable = false)
  private String lookupDetailOneId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "lookup_detail_id_many", nullable = false, foreignKey = @ForeignKey(name = "fk_reg_lookup_detail_relation_lookup_detail_id_many"))
	private LookupDetail lookupDetailMany;

  @Column(name = "lookup_detail_id_many", insertable = false, updatable = false)
  private String lookupDetailManyId;
	
}
