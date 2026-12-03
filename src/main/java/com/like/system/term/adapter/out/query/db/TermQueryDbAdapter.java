package com.like.system.term.adapter.out.query.db;

import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.bizcode.adapter.out.db.querydsl.BizCodeQueryResultDTO;
import com.like.system.term.application.port.in.term.TermQueryDTO;
import com.like.system.term.application.port.out.TermQueryDbPort;
import com.like.system.term.domain.QTermDictionary;
import com.like.system.term.domain.TermDictionary;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

@SecondaryAdapter
@Repository
public class TermQueryDbAdapter implements TermQueryDbPort {
	
	private final QTermDictionary qTermDictionary = QTermDictionary.termDictionary;
		
	private JPAQueryFactory  queryFactory;		

	public TermQueryDbAdapter(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;		
	}	
		
	@Override
	public List<TermDictionary> select(TermQueryDTO dto) {									
		return queryFactory.selectFrom(qTermDictionary)
						   .where(dto.getBooleanBuilder())
						   .fetch();
	}

	public List<TermQueryResultDTO> query(TermQueryDTO dto) {									
		return queryFactory
				.select(Projections.fields(TermQueryResultDTO.class,						
						qTermDictionary.modifiedAppUrl.as("clientAppUrl"),
						qTermDictionary.term,
						qTermDictionary.termEng,
						qTermDictionary.definition,
						qTermDictionary.status,
						qTermDictionary.system,
						qTermDictionary.columnName,
						qTermDictionary.size,
						qTermDictionary.comment,
						qTermDictionary.dataDomain.id.as("dataDomainId"),
						qTermDictionary.dataDomain.domainName.as("dataDomainName")
						))
				.from(qTermDictionary)			
				.where(dto.getBooleanBuilder())
				.fetch();
	}

}
