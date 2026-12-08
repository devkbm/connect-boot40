package com.like.system.webresource.adapter.in.command.rest;

import static com.like.core.web.util.ResponseEntityUtil.toOne;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.like.system.webresource.adapter.out.query.db.WebResourceSelect;
import com.like.system.webresource.application.port.in.select.WebResourceSelectDTO;

@PrimaryAdapter
@RestController
public class WebResourceSelectController {

	private WebResourceSelect useCase;
	
	public WebResourceSelectController(WebResourceSelect useCase) {
		this.useCase = useCase;		
	}
	
	@GetMapping("/api/system/webresource/{id}")
	public ResponseEntity<?> select(@PathVariable String id) {				
				 							
		WebResourceSelectDTO dto = this.useCase.get(id);
		
		return toOne(dto, String.format("%d 건 조회되었습니다.", dto != null ? 1 : 0));
	}	
}
