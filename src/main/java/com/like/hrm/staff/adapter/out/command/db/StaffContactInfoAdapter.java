package com.like.hrm.staff.adapter.out.command.db;

import java.util.List;
import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffContactInfoJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffContactInfoPort;
import com.like.hrm.staff.domain.staff.contact.ContactInfo;
import com.like.hrm.staff.domain.staff.contact.ContactInfoId;

@SecondaryAdapter
@Repository
public class StaffContactInfoAdapter implements StaffContactInfoPort {

	StaffContactInfoJpaRepository repository;
	
	StaffContactInfoAdapter(StaffContactInfoJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<ContactInfo> select(ContactInfoId id) {
		return this.repository.findById(id);
	}

	@Override
	public ContactInfo save(ContactInfo entity) {
		return this.repository.save(entity);
	}
	
	@Override
	public void save(List<ContactInfo> entityList) {
		this.repository.saveAll(entityList);
		
	}

	@Override
	public void delete(ContactInfoId id) {
		this.repository.deleteById(id);
	}

	

}
