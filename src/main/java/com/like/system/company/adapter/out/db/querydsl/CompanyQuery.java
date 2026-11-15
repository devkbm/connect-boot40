package com.like.system.company.adapter.out.db.querydsl;

import com.like.system.company.domain.QCompanyInfo;

public class CompanyQuery {

	QCompanyInfo company = QCompanyInfo.companyInfo;

	/*
	List<CompanyInfoDto> result = queryFactory
	    .select(Projections.constructor(
	        CompanyInfoDto.class,
	        company.id.id,
	        company.companyName,
	        company.businessRegistrationNumber,
	        company.coporationNumber,
	        company.establishmentDate,
	        company.nameOfRepresentative,
	        company.nameOfCoRepresentative1,
	        company.nameOfCoRepresentative2,
	        company.headOffice.address_type,
	        company.headOffice.post_number,
	        company.headOffice.main_address,
	        company.headOffice.sub_address,
	        company.businessLocation.address_type,
	        company.businessLocation.post_number,
	        company.businessLocation.main_address,
	        company.businessLocation.sub_address,
	        company.typeOfBusiness,
	        company.itemOfBusiness
	    ))
	    .from(company)
	    .where(company.id.id.eq("COMP001"))
	    .fetch();
	    */
}
