package com.like.system.menu_role.adapter.out.db.menu;

import static org.springframework.util.StringUtils.hasText;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.like.system.menu_role.adapter.in.web.menu.query.MenuQueryDTO;
import com.like.system.menu_role.adapter.in.web.menu.query.MenuQueryResultDTO;
import com.like.system.menu_role.adapter.out.db.menu.data.MenuJpaRepository;
import com.like.system.menu_role.domain.menu.QMenu;
import com.like.system.menu_role.domain.menu.QMenuGroup;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class MenuQueryDbAdapter  {

	MenuJpaRepository repository;	
	
	JPAQueryFactory queryFactory;
	private static final QMenu qMenu = QMenu.menu;
		
	MenuQueryDbAdapter(JPAQueryFactory queryFactory, MenuJpaRepository repository) {
		this.queryFactory = queryFactory;
		this.repository = repository;		
	}
		
	public List<MenuQueryResultDTO> selectList(MenuQueryDTO dto) {		
		//return this.repository.findAll(getBooleanBuilder(dto));
		return this.queryFactory
				.select(Projections.fields(MenuQueryResultDTO.class,
						qMenu.createdDt,
						Expressions.simplePath(String.class, qMenu.createdBy, "loggedUser").as("createdBy"),
						qMenu.modifiedDt,
						Expressions.simplePath(String.class, qMenu.modifiedBy, "loggedUser").as("modifiedBy"),
						qMenu.id.menuGroupId.companyCode,
						qMenu.id.menuGroupId.menuGroupCode,
						qMenu.id.menuCode,
						qMenu.name.as("menuName"),
						qMenu.appUrl,
						qMenu.appIcon.appIconType,
						qMenu.appIcon.appIcon,
						qMenu.parentMenuCode,
						qMenu.type.stringValue().as("menuType"),
						qMenu.sequence,
						qMenu.level						
						))
				.from(qMenu)
				.where(getBooleanBuilder(dto))
				.fetch();
										
	}
	
	
	private BooleanBuilder getBooleanBuilder(MenuQueryDTO dto) {																
		return new BooleanBuilder()
				.and(equalOrganizationCode(dto.companyCode()))
				.and(equalMenuGroupCode(dto.menuGroupCode()))
	//			.and(likeMenuId(this.menuId))
				.and(likeMenuName(dto.menuName()));
	}

	private BooleanExpression equalOrganizationCode(String companyCode) {					
		return QMenuGroup.menuGroup.id.companyCode.eq(companyCode);
	}
	
	private BooleanExpression equalMenuGroupCode(String menuGroupCode) {					
		return QMenuGroup.menuGroup.id.menuGroupCode.eq(menuGroupCode);
	}
	/*
	private BooleanExpression likeMenuId(String menuId) {
		return hasText(menuId) ? qType.id.like("%"+menuId+"%") : null;					
	}
	*/
	private BooleanExpression likeMenuName(String menuName) {
		return hasText(menuName) ? qMenu.name.like("%"+menuName+"%") : null;					
	}

}
