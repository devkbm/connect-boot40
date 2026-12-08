package com.like.system.webresource.application.port.in.select;

import lombok.Builder;
import lombok.Data;


@Builder
public record WebResourceSelectDTO(				
		String resourceId,		
		String resourceName,
		String resourceType,		
		String url,
		String description
		) {
}


/*
@Data
public class WebResourceFormSelectDTO {
	String resourceId;		
	String resourceName;
	String resourceType;		
	String url;
	String description;
}
*/