package com.like.system.term.adapter.out.query.db;

import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.term.adapter.out.command.db.data.DataDomainDictionaryJpaRepository;
import com.like.system.term.application.port.out.DataDomainQueryDbPort;
import com.like.system.term.domain.DataDomainDictionary;

@SecondaryAdapter
@Repository
public class DataDomainQueryDbAdapter implements DataDomainQueryDbPort {

	DataDomainDictionaryJpaRepository repository;
	
	DataDomainQueryDbAdapter(DataDomainDictionaryJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public List<DataDomainDictionary> select() {
		return this.repository.findAll();
	}

}
