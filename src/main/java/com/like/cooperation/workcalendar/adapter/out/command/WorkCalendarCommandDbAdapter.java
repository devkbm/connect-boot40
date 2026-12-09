package com.like.cooperation.workcalendar.adapter.out.command;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.cooperation.workcalendar.adapter.out.command.data.WorkCalendarJpaRepository;
import com.like.cooperation.workcalendar.application.port.out.WorkCalendarPort;
import com.like.cooperation.workcalendar.domain.WorkCalendar;

@SecondaryAdapter
@Repository
public class WorkCalendarCommandDbAdapter implements WorkCalendarPort {

	WorkCalendarJpaRepository repository;
	
	WorkCalendarCommandDbAdapter(WorkCalendarJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public WorkCalendar select(Long id) {
		return this.repository.findById(id).orElse(null);
	}

	@Override
	public void save(WorkCalendar entity) {
		this.repository.save(entity);		
	}

	@Override
	public void delete(Long id) {
		this.repository.deleteById(id);		
	}

}
