package com.like.cooperation.workcalendar.adapter.out.command;

import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.cooperation.workcalendar.adapter.out.command.data.WorkCalendarMemberJpaRepository;
import com.like.cooperation.workcalendar.application.port.out.WorkCalendarMemberPort;
import com.like.cooperation.workcalendar.domain.WorkCalendarMember;

@SecondaryAdapter
@Repository
public class WorkCalendarMemberCommandDbAdapter implements WorkCalendarMemberPort {

	WorkCalendarMemberJpaRepository repository;
	
	WorkCalendarMemberCommandDbAdapter(WorkCalendarMemberJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public void save(List<WorkCalendarMember> members) {
		this.repository.saveAll(members);
	}

	@Override
	public void delete(List<WorkCalendarMember> members) {
		this.repository.deleteAll(members);		
	}

}
