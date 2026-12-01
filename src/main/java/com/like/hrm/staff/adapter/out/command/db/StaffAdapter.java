package com.like.hrm.staff.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffPort;
import com.like.hrm.staff.domain.staff.Staff;

@SecondaryAdapter
@Repository
public class StaffAdapter implements StaffPort {

	StaffJpaRepository repository;
	
	StaffAdapter(StaffJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<Staff> select(Long staffId) {
		
		return this.repository.findById(staffId);
	}

	@Override
	public void save(Staff entity) {
		this.repository.save(entity);		
	}

	@Override
	public void delete(Long staffId) {		
		this.repository.deleteById(staffId);	
	}

}
