package com.like.hrm.staff.adapter.in.command.rest;

import java.time.LocalDate;

import lombok.Value;

@Value
public class StaffSelectDTO {
	String staffId;
	String staffNo;
	Long seq;
	String companyCode;
	String name;
	String nameEng;
	String nameChi;
	String rrn;
	String gender;
	LocalDate birthday;
	String imagePath;	
}