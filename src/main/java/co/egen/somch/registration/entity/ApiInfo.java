package co.egen.somch.registration.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "reg_api_info")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class ApiInfo {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    private String method;

    private String uri;

    @OneToMany(mappedBy = "apiInfo", fetch = FetchType.LAZY)
    private List<RoleApiInfo> roleApiInfoList;

    public ApiInfo(String id) {
        this.id = id;
    }
}
