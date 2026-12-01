package com.like.system.bizcode.adapter.out.db.querydsl;

import lombok.Data;

@Data
public class BizCodeQueryResultDTO {

	String clientAppUrl;
	String companyCode;
	String typeId;
	String code;
	String codeName;
	Boolean useYn;
	Integer sequence;
	String comment;
		
}
