package com.like.hrm.staff.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.command.db.data.StaffSchoolCareerJpaRepository;
import com.like.hrm.staff.application.port.out.staff.StaffSchoolCareerPort;
import com.like.hrm.staff.domain.staff.schoolcareer.StaffSchoolCareer;
import com.like.hrm.staff.domain.staff.schoolcareer.StaffSchoolCareerId;

@SecondaryAdapter
@Repository
public class StaffSchoolCareerAdapter implements StaffSchoolCareerPort {

	StaffSchoolCareerJpaRepository repository;
	
	StaffSchoolCareerAdapter(StaffSchoolCareerJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<StaffSchoolCareer> select(StaffSchoolCareerId id) {
		return this.repository.findById(id);
	}

	@Override
	public void save(StaffSchoolCareer entity) {
		this.repository.save(entity);
	}

	@Override
	public void delete(StaffSchoolCareerId id) {
		this.repository.deleteById(id);
	}

}
