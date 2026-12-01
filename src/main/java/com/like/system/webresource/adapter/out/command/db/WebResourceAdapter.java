package com.like.system.webresource.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.webresource.adapter.out.command.db.data.WebResourceJpaRepository;
import com.like.system.webresource.application.port.out.WebResourcePort;
import com.like.system.webresource.domain.WebResource;

@SecondaryAdapter
@Repository
public class WebResourceAdapter implements WebResourcePort {

	WebResourceJpaRepository repository;
	
	WebResourceAdapter(WebResourceJpaRepository repository) {
		this.repository = repository;
	}
	 
	@Override
	public boolean exists(String id) {
		return this.repository.existsById(id);
	}
	
	@Override
	public Optional<WebResource> select(String id) {							
		return this.repository.findById(id);			
	}

	@Override
	public void save(WebResource entity) {
		this.repository.save(entity);		
	}

	@Override
	public void delete(String id) {
		this.repository.deleteById(id);
	}
	
}
