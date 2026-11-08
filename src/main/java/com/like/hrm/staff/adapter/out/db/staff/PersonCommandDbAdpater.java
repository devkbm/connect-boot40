package com.like.hrm.staff.adapter.out.db.staff;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.adapter.out.db.staff.data.PersonJpaRepository;
import com.like.hrm.staff.application.port.out.staff.PersonCommandDbPort;
import com.like.hrm.staff.domain.staff.Person;

@SecondaryAdapter
@Repository
public class PersonCommandDbAdpater implements PersonCommandDbPort {

	PersonJpaRepository repository;
	
	PersonCommandDbAdpater(PersonJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<Person> select(String rrn) {
		//return this.repository.findOne(null);
		return null;
	}
	
	@Override
	public Optional<Person> select(Long id) {
		return this.repository.findById(id);
	}

	@Override
	public Person save(Person entity) {
		return this.repository.save(entity);
	}

	@Override
	public void delete(Long id) {
		this.repository.deleteById(id);
	}
	

}
