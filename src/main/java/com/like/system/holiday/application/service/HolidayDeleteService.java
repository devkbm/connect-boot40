package com.like.system.holiday.application.service;

import java.time.LocalDate;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.system.holiday.application.port.in.delete.HolidayDeleteUseCase;
import com.like.system.holiday.application.port.out.HolidayPort;

@Application
@Service
public class HolidayDeleteService implements HolidayDeleteUseCase {

	HolidayPort dbPort;
	
	public HolidayDeleteService(HolidayPort dbPort) {
		this.dbPort = dbPort;
	}
	
	@Override
	public void delete(String companyCode, LocalDate date) {
		this.dbPort.delete(companyCode, date);		
	}

}
