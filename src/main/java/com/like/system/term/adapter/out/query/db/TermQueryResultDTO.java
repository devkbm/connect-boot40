package com.like.system.term.adapter.out.query.db;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;

import lombok.Data;

/*
@Builder
public record TermSelectDTO(
		String companyCode,
		String clientAppUrl,			
		@NotEmpty(message = "용어는 필수 입력 값입니다.")
		String term,
		String termEng,
		String definition,
		String status,
		List<String> system,
		String columnName,
		String size,
		String comment,
		String dataDomainId,
		String dataDomainName			
		) {
	
}
*/

@Data
public class TermQueryResultDTO {	
	String clientAppUrl;			
	@NotEmpty(message = "용어는 필수 입력 값입니다.")
	String term;
	String termEng;
	String definition;
	String status;
	List<String> system;
	String columnName;
	String size;
	String comment;
	String dataDomainId;
	String dataDomainName;
}
