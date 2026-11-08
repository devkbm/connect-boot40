package com.like.hrm.staff.domain;

import java.time.LocalDate;

import com.like.core.jpa.domain.AbstractAuditEntity;
import com.like.hrm.staff.domain.staff.ResidentRegistrationNumber;
import com.like.hrm.staff.domain.staff.StaffName;

public abstract class AbstractStaffB extends AbstractAuditEntity {

	Long id;
	
	String companyCode;
	
	String staffNo;	
	
	StaffName name;
	
	ResidentRegistrationNumber residentRegistrationNumber;
	
	Boolean isStaff;
	
	String gender;
	
	LocalDate birthday;
	
	String workStateCode;
	
	String imagePath;
}
