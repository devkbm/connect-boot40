package com.like.system.webresource.adapter.out.command.db.data;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.ListQuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.like.system.webresource.application.port.in.select.WebResourceSelectDTO;
import com.like.system.webresource.domain.WebResource;

@Repository
public interface WebResourceJpaRepository extends JpaRepository<WebResource, String>, ListQuerydslPredicateExecutor<WebResource> {

	
	@Query("""
			select new com.like.system.webresource.application.port.in.select.WebResourceSelectDTO(
				m.id, m.name, m.type, m.url, m.description
			)			
			  from WebResource m
			 where m.id = :id  
			""")
	Optional<WebResourceSelectDTO> select(@Param("id") String id);
}
