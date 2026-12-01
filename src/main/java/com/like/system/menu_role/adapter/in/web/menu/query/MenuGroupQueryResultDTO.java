package com.like.system.menu_role.adapter.in.web.menu.query;

import java.time.LocalDateTime;

import lombok.Data;

/*
@Builder
public record MenuGroupQueryResultDTO(
		LocalDateTime createdDt,
		String createdBy,
		LocalDateTime modifiedDt,
		String modifiedBy,	
		String clientAppUrl,			
		String companyCode,
		String menuGroupCode,		
		String menuGroupName,
		String menuGroupUrl,
		String description,
		Long sequence
		) implements Serializable {		
}
*/

@Data
public class MenuGroupQueryResultDTO {
	LocalDateTime createdDt;
	String createdBy;
	LocalDateTime modifiedDt;
	String modifiedBy;	
	String clientAppUrl;			
	String companyCode;
	String menuGroupCode;		
	String menuGroupName;
	String menuGroupUrl;
	String description;
	Long sequence;
}