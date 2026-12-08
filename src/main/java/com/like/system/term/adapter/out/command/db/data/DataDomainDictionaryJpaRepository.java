package com.like.system.term.adapter.out.command.db.data;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.like.system.term.application.port.in.domain.DataDomainSelectDTO;
import com.like.system.term.domain.DataDomainDictionary;

@Repository
public interface DataDomainDictionaryJpaRepository extends JpaRepository<DataDomainDictionary, String> {
		
	@Query("""
			Select new com.like.system.term.application.port.in.domain.DataDomainSelectDTO(
				m.id, CAST(m.database AS string), m.domainName, m.dataType, m.comment 
			)
			  from DataDomainDictionary m
			 where m.id = :id  
			""")
	Optional<DataDomainSelectDTO> selectDTO(@Param("id") String id);
}
