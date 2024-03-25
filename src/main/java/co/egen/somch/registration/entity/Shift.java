package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "reg_shift")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Shift extends Auditable {
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "shift_name", unique = true)
  private String shiftName;

  @Column(name = "short_name")
  private String shortName;

  @Column(name = "from_time")
  private LocalTime fromTime;

  @Column(name = "to_time")
  private LocalTime toTime;

  @OneToMany(mappedBy = "shift", fetch = FetchType.LAZY)
  private List<EmployeeRoaster> employeeRoasterList;
}
