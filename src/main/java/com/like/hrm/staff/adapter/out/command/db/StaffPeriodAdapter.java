package com.like.hrm.staff.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffPeriodJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffPeriodPort;
import com.like.hrm.staff.domain.staff.period.StaffPeriod;
import com.like.hrm.staff.domain.staff.period.StaffPeriodId;

@SecondaryAdapter
@Repository
public class StaffPeriodAdapter implements StaffPeriodPort {

	StaffPeriodJpaRepository repository;
	
	StaffPeriodAdapter(StaffPeriodJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<StaffPeriod> select(StaffPeriodId id) {	
		return this.repository.findById(id);
	}

	@Override
	public void save(StaffPeriod entity) {
		this.repository.save(entity);
	}

	@Override
	public void delete(StaffPeriodId id) {
		this.repository.deleteById(id);
	}

}
