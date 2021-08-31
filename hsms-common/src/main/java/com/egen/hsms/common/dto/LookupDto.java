package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LookupDto {

	private String lookupName;
	private String lookupDescription;
	private String sqlWhereClause;
	private Integer status;

}
