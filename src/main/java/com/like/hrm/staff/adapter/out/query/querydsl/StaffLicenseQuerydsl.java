package com.like.hrm.staff.adapter.out.query.querydsl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.like.hrm.hrmcode.domain.QHrmCode;
import com.like.hrm.staff.domain.staff.QStaff;
import com.like.hrm.staff.domain.staff.license.QStaffLicense;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class StaffLicenseQuerydsl {
	
	JPAQueryFactory queryFactory;
	
	StaffLicenseQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}
		
	private final QStaff qStaff = QStaff.staff;
	private final QStaffLicense qLicense = QStaffLicense.staffLicense;
	
	public List<StaffLicenseQueryResultDTO> select(String companyCode, String staffNo) {	
		QHrmCode hrmCode = QHrmCode.hrmCode;
						
		return queryFactory
				.select(Projections.fields(StaffLicenseQueryResultDTO.class, 
						qStaff.companyCode,
						qStaff.staffNo,
						qStaff.name.as("staffName"),
						qLicense.id.seq,							
						qLicense.licenseType,
						hrmCode.codeName.as("licenseTypeName"),
						qLicense.licenseNumber,
						qLicense.dateOfAcquisition,
						qLicense.certificationAuthority,
						qLicense.comment
						)
				)
				.from(qLicense)
					.leftJoin(hrmCode)
					.on(hrmCode.id.typeId.eq("HR0011")
					.and(qLicense.licenseType.eq(hrmCode.id.code)))
				.where(qStaff.companyCode.eq(companyCode)
				  .and(qStaff.staffNo.eq(staffNo)))
				.fetch();
				
	}
}
