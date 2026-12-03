package com.like.system.webresource.adapter.out.query.db;

public record WebResourceQueryDTO(
		String resourceCode,
		String resourceName,
		String resourceType,
		String url,
		String description
		) {		
}
