package com.like.hrm.staff.application.port.in.staff.schoolcareer.query;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryPort;

import com.like.hrm.staff.adapter.out.query.querydsl.StaffSchoolCareerQueryResultDTO;

@PrimaryPort
public interface StaffSchoolCareerQueryUseCase {
	List<StaffSchoolCareerQueryResultDTO> select(String companyCode, String staffNo);
}
