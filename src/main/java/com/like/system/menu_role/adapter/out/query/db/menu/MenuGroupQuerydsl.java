package com.like.system.menu_role.adapter.out.query.db.menu;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.like.system.menu_role.domain.menu.QMenuGroup;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class MenuGroupQuerydsl {

	JPAQueryFactory queryFactory;
	private final QMenuGroup qMenuGroup = QMenuGroup.menuGroup;
	
	MenuGroupQuerydsl(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}		
	
	public List<MenuGroupQueryResultDTO> selectList(MenuGroupQueryDTO dto) {
		return queryFactory
				.select(Projections.fields(MenuGroupQueryResultDTO.class,
						qMenuGroup.createdDt,
						Expressions.simplePath(String.class, qMenuGroup.createdBy, "loggedUser").as("createdBy"),
						qMenuGroup.modifiedDt,
						Expressions.simplePath(String.class, qMenuGroup.modifiedBy, "loggedUser").as("modifiedBy"),
						qMenuGroup.id.companyCode,
						qMenuGroup.id.menuGroupCode,
						qMenuGroup.name.as("menuGroupName"),
						qMenuGroup.menuGroupUrl,
						qMenuGroup.description,
						qMenuGroup.sequence						
						))
				.from(qMenuGroup)
				.where(dto.getBooleanBuilder())
				.fetch();						
	}
	

}
