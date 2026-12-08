package com.like.system.term.application.port.in.domain;

import org.jmolecules.architecture.hexagonal.PrimaryPort;

@PrimaryPort
public interface DataDomainSelectUseCase {
	DataDomainSelectDTO select(String id);
	
}
