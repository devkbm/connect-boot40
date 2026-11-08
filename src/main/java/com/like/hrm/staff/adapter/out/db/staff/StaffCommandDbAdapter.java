package com.like.hrm.staff.adapter.out.db.staff;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.db.staff.data.StaffJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffCommandDbPort;
import com.like.hrm.staff.domain.staff.Staff;

@SecondaryAdapter
@Repository
public class StaffCommandDbAdapter implements StaffCommandDbPort {

	StaffJpaRepository repository;
	
	StaffCommandDbAdapter(StaffJpaRepository repository) {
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
