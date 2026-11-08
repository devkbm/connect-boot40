package com.like.hrm.staff.adapter.out.db.staff.querydsl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.like.hrm.hrmcode.domain.QHrmCode;
import com.like.hrm.staff.adapter.in.web.staff.StaffCurrentAppointmentQueryResultDTO;
import com.like.hrm.staff.adapter.in.web.staff.StaffQueryDTO;
import com.like.hrm.staff.adapter.in.web.staff.StaffQueryResultDTO;
import com.like.hrm.staff.adapter.in.web.staff.StaffSelectDTO;
import com.like.hrm.staff.domain.staff.QPerson;
import com.like.hrm.staff.domain.staff.QStaff;
import com.like.system.dept.domain.QDept;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;


@Repository
public class StaffQueryQuerydsl {

	private JPAQueryFactory queryFactory;		
	
	public StaffQueryQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}
	
	private final QStaff qStaff = QStaff.staff;
	private final QPerson qPerson = QPerson.person;
	
	public StaffSelectDTO select(Long staffId) {
		return queryFactory
				.select(Projections.fields(StaffSelectDTO.class, 
						qStaff.id.stringValue().as("staffId"),
						qStaff.staffNo,
						qStaff.seq,
						qStaff.companyCode,
						qPerson.name.name,
						qPerson.name.nameEng,
						qPerson.name.nameChi,
						qPerson.rrn,
						qPerson.gender,
						qPerson.birthday,
						qStaff.imagePath
						)
				)
				.from(qStaff)
				.join(qPerson)
				.where(qStaff.id.eq(staffId))
				.fetchFirst();
	}
		
	public List<StaffQueryResultDTO> getStaffList(StaffQueryDTO dto) {
		return null;
		/*
		return queryFactory
				.select(Projections.fields(StaffQueryResultDTO.class, 
						qStaff.id.companyCode,
						qStaff.id.staffNo,
						qStaff.name.name,
						qStaff.name.nameEng,
						qStaff.name.nameChi,
						qStaff.residentRegistrationNumber.number,
						qStaff.gender,
						qStaff.birthday,
						qStaff.imagePath
						)
				)
				.from(qStaff)
				.fetch();
				*/
	}
		
	public StaffCurrentAppointmentQueryResultDTO getStaffCurrentAppointment(String companyCode, String staffNo) {

		QDept blngDeptCode = QDept.dept;
		QDept workDeptCode = new QDept("workDeptCode");
		
		QHrmCode jobGroupCode = QHrmCode.hrmCode;
		QHrmCode jobPositionCode = new QHrmCode("jobPositionCode");
		QHrmCode occupationCode = new QHrmCode("occupationCode");
		QHrmCode jobGradeCode = new QHrmCode("jobGradeCode");
		QHrmCode payStepCode = new QHrmCode("payStepCode");
		QHrmCode jobCode = new QHrmCode("jobCode");			
				
		
		return null;
		/*
		return queryFactory				
				.select(Projections.fields(StaffCurrentAppointmentQueryResultDTO.class,
						qStaff.id.companyCode,
						qStaff.id.staffNo,
						qStaff.currentAppointment.blngDeptCode,
						blngDeptCode.deptNameKorean.as("blngDeptName"),
						qStaff.currentAppointment.workDeptCode,
						workDeptCode.deptNameKorean.as("workDeptName"),
						qStaff.currentAppointment.jobGroupCode,
						jobGroupCode.codeName.as("jobGroupName"),
						qStaff.currentAppointment.jobPositionCode,
						jobPositionCode.codeName.as("jobPositionName"),
						qStaff.currentAppointment.occupationCode,
						occupationCode.codeName.as("occupationName"),
						qStaff.currentAppointment.jobGradeCode,
						jobGradeCode.codeName.as("jobGradeName"),
						qStaff.currentAppointment.payStepCode,
						payStepCode.codeName.as("payStepName"),
						qStaff.currentAppointment.jobCode,
						jobCode.codeName.as("jobName")
				))
				.from(qStaff)				
				.leftJoin(blngDeptCode)
					.on(blngDeptCode.id.companyCode.eq(qStaff.id.companyCode)
		   			.and(blngDeptCode.id.deptCode.eq(qStaff.currentAppointment.blngDeptCode)))
				.leftJoin(workDeptCode)
		   			.on(workDeptCode.id.companyCode.eq(qStaff.id.companyCode)
		   			.and(workDeptCode.id.deptCode.eq(qStaff.currentAppointment.workDeptCode)))
		   		.leftJoin(jobGroupCode)
			   		.on(jobGroupCode.id.typeId.eq("HR0001")
			   		.and(qStaff.currentAppointment.jobGroupCode.eq(jobGroupCode.id.code)))
			   	.leftJoin(jobPositionCode)
			   		.on(jobPositionCode.id.typeId.eq("HR0002")
			   		.and(qStaff.currentAppointment.jobPositionCode.eq(jobPositionCode.id.code)))
			   	.leftJoin(occupationCode)
			   		.on(occupationCode.id.typeId.eq("HR0003")
			   		.and(qStaff.currentAppointment.occupationCode.eq(occupationCode.id.code)))
			   	.leftJoin(jobGradeCode)
			   		.on(jobGradeCode.id.typeId.eq("HR0004")
			   		.and(qStaff.currentAppointment.jobGradeCode.eq(jobGradeCode.id.code)))
			   	.leftJoin(payStepCode)
			   		.on(payStepCode.id.typeId.eq("HR0005")
			   		.and(qStaff.currentAppointment.payStepCode.eq(payStepCode.id.code)))
			   	.leftJoin(jobCode)
			   		.on(jobCode.id.typeId.eq("HR0006")
			   		.and(qStaff.currentAppointment.jobCode.eq(jobCode.id.code)))				   
			   	.where(qStaff.id.companyCode.eq(companyCode)
				  .and(qStaff.id.staffNo.eq(staffNo)))
			   	.fetchFirst();		
			   	*/		   	
	}
				
	

}
