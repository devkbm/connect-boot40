package com.like.hrm.staff.adapter.out.query.querydsl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.like.hrm.hrmcode.domain.QHrmCode;
import com.like.hrm.staff.domain.staff.QStaff;
import com.like.hrm.staff.domain.staff.dutyresponsibility.QStaffDuty;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class StaffDutyResponsibilityQuerydsl {
	
	JPAQueryFactory queryFactory;
	
	StaffDutyResponsibilityQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}
	
	private final QStaff qStaff = QStaff.staff;
	private final QStaffDuty qDuty = QStaffDuty.staffDuty;
	
	public List<StaffDutyResponsibilityQueryResultDTO> select(String companyCode, String staffNo) {
		QHrmCode hrmCode = QHrmCode.hrmCode;
							
		return queryFactory
				.select(Projections.fields(StaffDutyResponsibilityQueryResultDTO.class, 
						qStaff.companyCode,
						qStaff.staffNo,
						qStaff.name.as("staffName"),
						qDuty.id.seq,								
						qDuty.dutyResponsibilityCode,
						hrmCode.codeName.as("dutyResponsibilityName"),
						qDuty.fromDate,
						qDuty.toDate,
						qDuty.isPayApply
						)
				)
				.from(qStaff)
				.join(qDuty)
					.leftJoin(hrmCode)
					.on(hrmCode.id.typeId.eq("HR0008")
					.and(qDuty.dutyResponsibilityCode.eq(hrmCode.id.code)))
				.where(qStaff.companyCode.eq(companyCode)
				  .and(qStaff.staffNo.eq(staffNo)))
				.fetch();
		
	}
}
