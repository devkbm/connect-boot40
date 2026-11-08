package com.like.hrm.staff.application.port.out.staff;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryPort;

import com.like.hrm.staff.domain.staff.Staff;

@SecondaryPort
public interface StaffCommandDbPort {
	
	Optional<Staff> select(Long staffId);
	
	void save(Staff entity);
	
	void delete(Long staffId);

}
