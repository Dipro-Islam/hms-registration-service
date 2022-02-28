package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class LookupEnumDto {

	private String id;
	
	@NotEmpty
	private String lookupKey;
	
	@NotEmpty
	private String lookupName;
	
	private String lookupDescription;
	
}
