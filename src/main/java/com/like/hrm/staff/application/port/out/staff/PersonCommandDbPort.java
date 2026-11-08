package com.like.hrm.staff.application.port.out.staff;

import java.util.Optional;

import com.like.hrm.staff.domain.staff.Person;

public interface PersonCommandDbPort {

	Optional<Person> select(String rrn);
	
	Optional<Person> select(Long id);	

	Person save(Person entity);
	
	void delete(Long id);
	
}
