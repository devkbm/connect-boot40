package com.like.system.dept.adapter.out.db.query;

import static org.springframework.util.StringUtils.hasText;

import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.dept.adapter.in.web.query.DeptQueryDTO;
import com.like.system.dept.adapter.in.web.query.DeptQueryResultDTO;
import com.like.system.dept.domain.QDept;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;

@SecondaryAdapter
@Repository
public class DeptQuerydsl {
	
	JPAQueryFactory queryFactory;
	private static final QDept qDept = QDept.dept;
		
	public DeptQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}	
		
	public List<DeptQueryResultDTO> select(DeptQueryDTO dto) {
		return this.queryFactory
					.select(Projections.fields(DeptQueryResultDTO.class,
							qDept.createdDt,
							qDept.createdBy,
							qDept.modifiedDt,
							qDept.modifiedBy,
							qDept.modifiedAppUrl.as("clientAppUrl"),
							qDept.parentDeptCode,
							qDept.id.companyCode,
							qDept.id.deptCode,
							qDept.deptNameKorean,
							qDept.deptAbbreviationKorean,
							qDept.deptNameEnglish,
							qDept.deptAbbreviationEnglish,
							qDept.period.from.as("fromDate"),
							qDept.period.to.as("toDate"),
							qDept.seq,
							qDept.comment
							))
					.from(qDept)
					.where(this.getCondition(dto))
					.fetch();
		
	}
		
	public BooleanBuilder getCondition(DeptQueryDTO dto) {
				
		BooleanBuilder builder = new BooleanBuilder();
		
		builder
			.and(eqOrganizationCode(dto.company()))
			.and(likeDeptCode(dto.deptCode()))
			.and(likeDeptName(dto.deptName()));
													
		return builder;
	}
	
	private BooleanExpression eqOrganizationCode(String companyCode) {
		return hasText(companyCode) ? qDept.id.companyCode.eq(companyCode) : null;										
	}
			
	private BooleanExpression likeDeptCode(String deptCode) {
		return hasText(deptCode) ? qDept.id.deptCode.like("%"+deptCode+"%") : null;					
	}
	
	private BooleanExpression likeDeptName(String deptName) {			
		return hasText(deptName) ? qDept.deptNameKorean.like("%"+deptName+"%") : null;			
	}
	
}
