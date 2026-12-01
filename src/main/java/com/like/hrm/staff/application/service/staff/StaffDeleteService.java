package com.like.hrm.staff.application.service.staff;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.hrm.staff.application.port.in.staff.StaffDeleteUseCase;
import com.like.hrm.staff.application.port.out.staff.StaffPort;

@Application
@Service
public class StaffDeleteService implements StaffDeleteUseCase {

	StaffPort dbPort;
	
	StaffDeleteService(StaffPort dbPort) {
		this.dbPort = dbPort;
	}
	
	@Override
	public void delete(String companyCode, String id) {
		//this.dbPort.delete(companyCode, id);		
	}

}
