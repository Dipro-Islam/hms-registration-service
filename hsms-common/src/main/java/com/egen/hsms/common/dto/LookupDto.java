package com.egen.hsms.common.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LookupDto {

	@NotEmpty
	private String lookupName;
	private String lookupDescription;
	private String sqlWhereClause;
	private Integer status;

}
