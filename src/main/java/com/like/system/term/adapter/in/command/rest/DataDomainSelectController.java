package com.like.system.term.adapter.in.command.rest;

import static com.like.core.web.util.ResponseEntityUtil.toOne;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;

import com.like.system.term.application.port.in.domain.DataDomainSelectDTO;
import com.like.system.term.application.port.in.domain.DataDomainSelectUseCase;

@PrimaryAdapter
@RestController
public class DataDomainSelectController {

	DataDomainSelectUseCase useCase;
	
	DataDomainSelectController(DataDomainSelectUseCase useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/system/datadomin/{id}")
	public ResponseEntity<?> get(@PathVariable String id) {
		
		DataDomainSelectDTO dto = useCase.select(id);								
		
		return toOne(dto, MessageUtil.getQueryMessage(dto == null ? 0 : 1));
	}
}
