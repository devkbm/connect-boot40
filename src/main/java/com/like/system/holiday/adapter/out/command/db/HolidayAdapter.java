package com.like.system.holiday.adapter.out.command.db;

import java.time.LocalDate;
import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.holiday.adapter.out.command.db.data.HolidayJpaRepository;
import com.like.system.holiday.application.port.out.HolidayPort;
import com.like.system.holiday.domain.Holiday;
import com.like.system.holiday.domain.HolidayId;

@SecondaryAdapter
@Repository
public class HolidayAdapter implements HolidayPort {

	HolidayJpaRepository repository;
	
	HolidayAdapter(HolidayJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public boolean exists(String companyCode, LocalDate date) {
		return this.repository.existsById(new HolidayId(companyCode, date));
	}
	
	@Override
	public Optional<Holiday> select(String companyCode, LocalDate date) {
		return this.repository.findById(new HolidayId(companyCode, date));
	}

	@Override
	public void save(Holiday entity) {
		this.repository.save(entity);		
	}

	@Override
	public void delete(String companyCode, LocalDate date) {
		this.repository.deleteById(new HolidayId(companyCode, date));		
	}

}
