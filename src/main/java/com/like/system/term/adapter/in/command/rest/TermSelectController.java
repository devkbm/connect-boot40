package com.like.system.term.adapter.in.command.rest;

import static com.like.core.web.util.ResponseEntityUtil.toOne;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.term.application.port.in.term.TermSelectDTO;
import com.like.system.term.application.port.in.term.TermSelectUseCase;

@PrimaryAdapter
@RestController
public class TermSelectController {

	TermSelectUseCase useCase;
	
	TermSelectController(TermSelectUseCase useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/system/terms/{id}")
	public ResponseEntity<?> getTerm(@PathVariable String id) {
		
		TermSelectDTO term = useCase.select(id);								
		
		return toOne(term, MessageUtil.getQueryMessage(term == null ? 0 : 1));
	}		
}
