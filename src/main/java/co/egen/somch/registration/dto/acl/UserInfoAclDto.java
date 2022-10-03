package co.egen.somch.registration.dto.acl;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class UserInfoAclDto {
	
	private String userId;
	private String name;
	private String password;
	private String username;
	private Integer status;
	private List<String> roles;
	
}
