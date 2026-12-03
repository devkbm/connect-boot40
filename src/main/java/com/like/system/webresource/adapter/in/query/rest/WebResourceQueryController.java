package com.like.system.webresource.adapter.in.query.rest;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.ArrayList;
import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.common.dto.HtmlSelectOptionRecord;
import com.like.system.webresource.adapter.out.query.db.WebResourceQueryDTO;
import com.like.system.webresource.adapter.out.query.db.WebResourceQueryResultDTO;
import com.like.system.webresource.adapter.out.query.db.WebResourceQuerydsl;
import com.like.system.webresource.domain.WebResourceType;

@PrimaryAdapter
@RestController
public class WebResourceQueryController {

	private WebResourceQuerydsl useCase;
	
	public WebResourceQueryController(WebResourceQuerydsl useCase) {
		this.useCase = useCase; 
	}
	
	@GetMapping("/api/system/webresource")
	public ResponseEntity<?> getWebResourceList(WebResourceQueryDTO condition) {
										
		List<WebResourceQueryResultDTO> dtoList = useCase.getList(condition);
		
		return toList(dtoList, String.format("%d 건 조회되었습니다.", dtoList.size())); 
	}
	
	@GetMapping("/api/system/webresource/resourcetype")
	public ResponseEntity<?> getWebResourceTypeList() {				
		
		List<HtmlSelectOptionRecord> list = new ArrayList<HtmlSelectOptionRecord>();
		
		for (WebResourceType type : WebResourceType.values()) {			
			list.add(new HtmlSelectOptionRecord(type.label(), type.toString()));
		}
		
		return toList(list, String.format("%d 건 조회되었습니다.", list.size()));
	}
}
