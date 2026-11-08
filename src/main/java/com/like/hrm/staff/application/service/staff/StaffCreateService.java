package com.like.hrm.staff.application.service.staff;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.hrm.staff.application.port.in.staff.StaffCreateDTO;
import com.like.hrm.staff.application.port.in.staff.StaffCreateUseCase;
import com.like.hrm.staff.application.port.out.staff.PersonCommandDbPort;
import com.like.hrm.staff.application.port.out.staff.StaffCommandDbPort;
import com.like.hrm.staff.domain.staff.Staff;
import com.like.hrm.staff.domain.staff.StaffName;
import com.like.hrm.staff.domain.staff.StaffNoCreateStrategy;

import jakarta.persistence.EntityExistsException;

@Application
@Service
public class StaffCreateService implements StaffCreateUseCase {

	PersonCommandDbPort personDbPort;
	StaffCommandDbPort staffDbPort;
	
	StaffCreateService(PersonCommandDbPort personDbPort, StaffCommandDbPort staffDbPort) {
		this.personDbPort = personDbPort;
		this.staffDbPort = staffDbPort;
	}
	
	@Override
	public void create(StaffCreateDTO dto) {
		if (isExistStaff(dto.companyCode(), dto.staffNo())) throw new EntityExistsException("동일 직원번호가 존재합니다 : " + dto.getStaffId());

		StaffNoCreateStrategy strategy = () -> dto.staffNo();
		
		
		Staff staff = null; /*new Staff(
				dto.companyCode(),
				strategy,
				new StaffName(dto.name(), dto.nameEng(), dto.nameEng()),
				dto.residentRegistrationNumber()
				);*/
		
		staff.createdAppUrl(dto.clientAppUrl());
									
		staffDbPort.save(staff);
	}
	
	private boolean isExistStaff(String companyCode, String staffNo) {
		return false;
		//return staffDbPort.select(companyCode, staffNo).isPresent();
	}	

}
