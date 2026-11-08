package com.like.system.menu_role.adapter.in.web.menu.query;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class MenuQueryResultDTO {
	LocalDateTime createdDt;
	String createdBy;
	LocalDateTime modifiedDt;
	String modifiedBy;
	String clientAppUrl;						
	String companyCode;
	@NotEmpty
	String menuGroupCode;
	String menuCode;			
	@NotEmpty
	String menuName;
	String appUrl;
	String appIconType;
	String appIcon;
	String parentMenuCode;
	String menuType;
	long sequence;
	long level;
			
}
