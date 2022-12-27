package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.ModuleEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "reg_api_info",
  uniqueConstraints = {
    @UniqueConstraint(name = "uk_reg_api_info", columnNames = {"method", "uri"})
  })
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class ApiInfo {

    @Id
    private String id;

    @Column(name = "method")
    private String method;

    @Column(name = "uri")
    private String uri;

    @Column(name = "module_enum_key")
    @Enumerated(EnumType.STRING)
    private ModuleEnum moduleEnumKey;

    @OneToMany(mappedBy = "apiInfo", fetch = FetchType.LAZY)
    private List<RoleApiInfo> roleApiInfoList;

    public ApiInfo(String id) {
        this.id = id;
    }
}
