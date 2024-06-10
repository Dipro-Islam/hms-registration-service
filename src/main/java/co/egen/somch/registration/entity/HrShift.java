package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "reg_hr_shift")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class HrShift extends Auditable {
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "hr_shift_enum_key", unique = true)
  @Enumerated(EnumType.STRING)
  private HrShiftEnum hrShiftEnumKey;

  @Column(name = "hr_shift_enum_value")
  private String hrShiftEnumValue;

//  @Column(name = "name", unique = true)
//  private String name;

  @Column(name = "short_name")
  private String shortName;

  @Column(name = "from_time")
  private LocalTime fromTime;

  @Column(name = "to_time")
  private LocalTime toTime;

  @OneToMany(mappedBy = "hrShift", fetch = FetchType.LAZY)
  private List<EmployeeRoaster> employeeRoasterList;

  public HrShift(String id) {
    this.id = id;
  }
}
