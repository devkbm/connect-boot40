package com.like.cooperation.workcalendar.application.service;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.like.cooperation.workcalendar.application.port.in.event.select.WorkCalendarEventResponseDTO;
import com.like.cooperation.workcalendar.application.port.in.event.select.WorkCalendarEventSelectUseCase;
import com.like.cooperation.workcalendar.application.port.out.WorkCalendarEventDbPort;

@Application
@Transactional
@Service
public class WorkCalendarEventSelectService implements WorkCalendarEventSelectUseCase {

	WorkCalendarEventDbPort dbPort;
	
	WorkCalendarEventSelectService(WorkCalendarEventDbPort dbPort) {
		this.dbPort = dbPort;
	}
	
	@Override
	public WorkCalendarEventResponseDTO select(Long id) {
		return WorkCalendarEventResponseDTO.toDTO(this.dbPort.select(id));
	}

}
