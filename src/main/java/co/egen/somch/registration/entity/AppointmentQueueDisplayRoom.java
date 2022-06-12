package co.egen.somch.registration.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;

@Entity
@Table(name = "reg_appointment_queue_display_room")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class AppointmentQueueDisplayRoom {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fk_Room_id", nullable = false)
	private Room room;
	
	@Column(name = "fk_Room_id", insertable = false, updatable = false)
	private String roomId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fk_LookupDetail_id", nullable = false)
	private LookupDetail lookupDetail;
	
	@Column(name = "fk_LookupDetail_id", insertable = false, updatable = false)
	private String lookupDetailId;
	
}
