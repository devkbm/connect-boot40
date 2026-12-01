package com.like.hrm.staff.adapter.out.query.querydsl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

import com.like.hrm.hrmcode.domain.QHrmCode;
import com.like.hrm.staff.domain.staff.QStaff;
import com.like.hrm.staff.domain.staff.family.QStaffFamily;


@Repository
public class StaffFamilyQuerydsl {
		
	JPAQueryFactory queryFactory;
	
	StaffFamilyQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}
	
	private final QStaff qStaff = QStaff.staff;
	private final QStaffFamily qFamily = QStaffFamily.staffFamily;
		
	public List<StaffFamilyQueryResultDTO> select(String companyCode, String staffNo) {
 
		QHrmCode hrmCode = QHrmCode.hrmCode;
		
		
		
		return queryFactory
				.select(Projections.fields(StaffFamilyQueryResultDTO.class, 
						qStaff.companyCode,
						qStaff.staffNo,
						qStaff.name.as("staffName"),
						qFamily.id.seq,
						qFamily.name.as("familyName"),
						qFamily.residentRegistrationNumber.as("familyRRN"),
						qFamily.relation.as("familyRelationCode"),
						hrmCode.codeName.as("familyRelationName"),
						qFamily.occupation,
						qFamily.schoolCareerType,
						qFamily.comment
					)
				)
				.from(qStaff)
				.join(qFamily)
					.leftJoin(hrmCode)
					.on(hrmCode.id.typeId.eq("HR0008")
					.and(qFamily.relation.eq(hrmCode.id.code)))
				.where(qStaff.companyCode.eq(companyCode)
				  .and(qStaff.staffNo.eq(staffNo)))
				.fetch();
		
	}
}
