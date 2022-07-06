package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "reg_branch", uniqueConstraints = {
    @UniqueConstraint(name = "uk_branch_name", columnNames = "name")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Branch extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @OneToMany(mappedBy = "branch", fetch = FetchType.LAZY)
  private List<EmployeeBranch> employeeBranchList;

  public Branch(String id) {
    this.id = id;
  }
}
