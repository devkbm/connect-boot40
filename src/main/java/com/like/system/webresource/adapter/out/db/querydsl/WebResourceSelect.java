package com.like.system.webresource.adapter.out.db.querydsl;

import org.springframework.stereotype.Repository;

import com.like.system.webresource.adapter.in.web.command.WebResourceFormSelectDTO;
import com.like.system.webresource.domain.QWebResource;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

@Repository
public class WebResourceSelect {

JPAQueryFactory queryFactory;
	
	private final QWebResource qWebResource = QWebResource.webResource;
	
	public WebResourceSelect(JPAQueryFactory queryFactory) {
		this.queryFactory = queryFactory;
	}
			
	public WebResourceFormSelectDTO get(String id) {
		return queryFactory
				.select(Projections.fields(WebResourceFormSelectDTO.class,							
						qWebResource.id.as("resourceId"),
						qWebResource.name.as("resourceName"),
						qWebResource.type.as("resourceType"),
						qWebResource.url,
						qWebResource.description
						)
				)
				.from(qWebResource)
				.where(qWebResource.id.eq(id))
				.fetchFirst();
				           
	}
	
}
