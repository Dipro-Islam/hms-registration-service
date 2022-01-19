package co.egen.somch.registration.entity;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Getter
@Setter
@Table(name = "reg_price_setup")
@ToString
public class PriceSetup extends Auditable {
	
	@Id
	@GeneratedValue(generator="uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "ticketPrice")
	private Integer ticketPrice;
	
}
