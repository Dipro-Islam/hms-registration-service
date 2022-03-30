package co.egen.somch.registration.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "reg_lookup_detail_relation")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class LookupDetailRelation extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	
	@Column(name = "lookupDetailIdOne")
	private String lookupDetailIdOne;
	
	@Column(name = "lookupDetailIdMany")
	private String lookupDetailIdMany;
	
}
