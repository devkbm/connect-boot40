package com.like.system.webresource.adapter.in.command.rest;

import lombok.Builder;
import lombok.Data;

/*
@Builder
public record WebResourceFormSelectDTO(				
		String resourceId,		
		String resourceName,
		String resourceType,		
		String url,
		String description
		) {
}
*/


@Data
public class WebResourceFormSelectDTO {
	String resourceId;		
	String resourceName;
	String resourceType;		
	String url;
	String description;
}