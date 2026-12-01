package com.like.hrm.staff.adapter.out.query.querydsl;

import java.time.LocalDate;

import lombok.Data;

/*
public record StaffQueryResultDTO(			
		String companyCode,
		String staffNo,
		String name,
		String nameEng,
		String nameChi,
		String residentRegistrationNumber,
		String gender,
		LocalDate birthday,
		String imagePath
		) {
			
}
*/
@Data
public class StaffQueryResultDTO {			
	String companyCode;
	String staffNo;
	Long seq;
	String name;
	String nameEng;
	String nameChi;
	String rrn;
	String gender;
	LocalDate birthday;
	String imagePath;			
}