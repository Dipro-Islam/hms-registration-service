package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "reg_role", uniqueConstraints = {
  @UniqueConstraint(name = "uk_roleh_name", columnNames = "name")
})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Role  extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    private String name;

    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<RoleApiInfo> roleApiInfoList;

    private Boolean systemAdminFlag;

    @Column(length=2485760,name = "uiComponentAclMetaDtoForRoleJson") // length=10485760 is max
    private String uiComponentAclMetaDtoForRoleJson;  // { version: 'v1',uiComponentAclDtoIdList: ['1','4','4-1']}

    public Role(String id) {
        this.id = id;
    }
}
