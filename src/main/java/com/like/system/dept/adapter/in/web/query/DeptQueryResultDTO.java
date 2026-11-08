package com.like.system.dept.adapter.in.web.query;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import lombok.Data;

@Data
public class DeptQueryResultDTO {
	LocalDateTime createdDt;
	String createdBy;
	LocalDateTime modifiedDt;
	String modifiedBy;
	String clientAppUrl;
	String parentDeptCode;					
	String companyCode;	
	String deptCode;	
	String deptNameKorean;
	String deptAbbreviationKorean;
	String deptNameEnglish;
	String deptAbbreviationEnglish;
	@DateTimeFormat(iso = ISO.DATE  )
	LocalDate fromDate;
	@DateTimeFormat(iso = ISO.DATE  )
	//@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
	LocalDate toDate;
	Integer seq;
	String comment;
		

}
