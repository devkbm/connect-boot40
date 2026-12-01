package com.like.hrm.staff.application.service.staff.schoolcareer;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.hrm.staff.application.port.in.staff.schoolcareer.delete.StaffSchoolCareerDeleteUseCase;
import com.like.hrm.staff.application.port.out.staff.StaffPort;
import com.like.hrm.staff.domain.staff.Staff;

import jakarta.persistence.EntityNotFoundException;

@Application
@Service
public class StaffSChoolCareerDeleteService implements StaffSchoolCareerDeleteUseCase {

	StaffPort dbPort;
	
	StaffSChoolCareerDeleteService(StaffPort dbPort) {
		this.dbPort = dbPort;
	}
	
	@Override
	public void delete(String companyCode, String staffNo, Long seq) {
		Staff staff = null; /* dbPort.select(companyCode, staffNo)
							.orElseThrow(() -> new EntityNotFoundException(staffNo + " 직원정보가 존재하지 않습니다."));*/
		staff.schoolCareerList().remove(staff, seq);
		
		this.dbPort.save(staff);
	}

}
