package com.like.cooperation.board.adapter.out.query.querydsl;

import lombok.Data;

@Data
public class BoardQueryResultDTO {
	String clientAppUrl;
	String companyCode;
	String boardId;
	String boardParentId;
	String boardType;
	String boardName;
	String boardDescription;			
	Boolean useYn;			
	long sequence;	
}