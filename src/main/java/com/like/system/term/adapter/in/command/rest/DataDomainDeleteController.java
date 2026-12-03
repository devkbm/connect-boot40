package com.like.system.term.adapter.in.command.rest;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.term.application.port.in.domain.DataDomainDeleteUseCase;

@PrimaryAdapter
@RestController
public class DataDomainDeleteController {

	DataDomainDeleteUseCase useCase;
	
	DataDomainDeleteController(DataDomainDeleteUseCase useCase) {
		this.useCase = useCase;
	}
	
	@DeleteMapping("/api/system/datadomin/{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
								
		useCase.delete(id);										
		
		return toList(null, MessageUtil.getDeleteMessage(1));
	}
}
