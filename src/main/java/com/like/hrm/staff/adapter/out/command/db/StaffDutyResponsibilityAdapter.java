package com.like.hrm.staff.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffDutyResponsibilityJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffDutyResponsibilityPort;
import com.like.hrm.staff.domain.staff.dutyresponsibility.StaffDuty;
import com.like.hrm.staff.domain.staff.dutyresponsibility.StaffDutyId;

@SecondaryAdapter
@Repository
public class StaffDutyResponsibilityAdapter implements StaffDutyResponsibilityPort {

	StaffDutyResponsibilityJpaRepository repository;
	
	StaffDutyResponsibilityAdapter(StaffDutyResponsibilityJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<StaffDuty> select(StaffDutyId id) {
		return this.repository.findById(id);
	}

	@Override
	public void save(StaffDuty entity) {
		this.repository.save(entity);
	}

	@Override
	public void delete(StaffDutyId id) {
		this.repository.deleteById(id);		
	}

}
