package com.like.system.term.application.port.out;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryPort;

import com.like.system.term.application.port.in.domain.DataDomainSelectDTO;
import com.like.system.term.domain.DataDomainDictionary;

@SecondaryPort
public interface DataDomainCommandDbPort {
	
	Optional<DataDomainSelectDTO> selectDTO(String id);
	
	DataDomainDictionary select(String id);
	
	void save(DataDomainDictionary entity);
	
	void delete(String id);
}
