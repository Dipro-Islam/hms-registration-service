package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
public class LookupEnumDto {

	private String id;
	@NotEmpty
	private String lookupName;
	private String lookupDescription;
	private Integer status;

}
