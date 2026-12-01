package com.like.hrm.staff.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffLicenseJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffLicensePort;
import com.like.hrm.staff.domain.staff.license.StaffLicense;
import com.like.hrm.staff.domain.staff.license.StaffLicenseId;

@SecondaryAdapter
@Repository
public class StaffLicenseAdapter implements StaffLicensePort {

	StaffLicenseJpaRepository repository;
	
	StaffLicenseAdapter(StaffLicenseJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<StaffLicense> select(StaffLicenseId id) {
		return this.repository.findById(id);
	}

	@Override
	public void save(StaffLicense entity) {
		this.repository.save(entity);
	}

	@Override
	public void delete(StaffLicenseId id) {
		this.repository.deleteById(id);
	}

}
