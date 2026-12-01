package com.like.hrm.staff.application.service.staff.contact;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.hrm.staff.application.port.in.staff.contact.select.StaffContactSelectDTO;
import com.like.hrm.staff.application.port.in.staff.contact.select.StaffContactSelectDTOMapper;
import com.like.hrm.staff.application.port.in.staff.contact.select.StaffContractSelectUseCase;
import com.like.hrm.staff.application.port.out.staff.StaffPort;
import com.like.hrm.staff.domain.staff.Staff;

@Application
@Service
public class StaffContractSelectService implements StaffContractSelectUseCase {

	StaffPort dbPort;
	
	StaffContractSelectService(StaffPort dbPort) {
		this.dbPort = dbPort;
	}

	@Override
	public StaffContactSelectDTO select(String companyCode, String staffNo) {
		Staff staff = null; /* dbPort.select(companyCode, staffNo).orElse(null);*/
		 
		return StaffContactSelectDTOMapper.toDTO(staff);
	}
}
