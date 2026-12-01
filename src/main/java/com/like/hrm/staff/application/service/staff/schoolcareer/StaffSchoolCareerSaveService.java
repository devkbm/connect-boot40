package com.like.hrm.staff.application.service.staff.schoolcareer;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.like.hrm.staff.application.port.in.staff.schoolcareer.save.StaffSchoolCareerSaveDTO;
import com.like.hrm.staff.application.port.in.staff.schoolcareer.save.StaffSchoolCareerSaveUseCase;
import com.like.hrm.staff.application.port.out.staff.StaffPort;
import com.like.hrm.staff.application.port.out.staff.StaffSchoolCareerPort;
import com.like.hrm.staff.domain.staff.Staff;
import com.like.hrm.staff.domain.staff.schoolcareer.StaffSchoolCareer;
import com.like.hrm.staff.domain.staff.schoolcareer.StaffSchoolCareerId;

import jakarta.persistence.EntityNotFoundException;

@Transactional
@Application
@Service
public class StaffSchoolCareerSaveService implements StaffSchoolCareerSaveUseCase {

	StaffPort staffDbPort;
	StaffSchoolCareerPort schoolCareerDbPort;
	
	StaffSchoolCareerSaveService(StaffPort staffDbPort, StaffSchoolCareerPort schoolCareerDbPort) {
		this.staffDbPort = staffDbPort;
		this.schoolCareerDbPort = schoolCareerDbPort;
	}
	
	@Override
	public void save(StaffSchoolCareerSaveDTO dto) {
		Staff staff = null; /* staffDbPort.select(dto.companyCode(), dto.staffId())
							.orElseThrow(() -> new EntityNotFoundException(dto.staffId() + " 직원정보가 존재하지 않습니다."));		*/
		StaffSchoolCareer entity = this.schoolCareerDbPort.select(new StaffSchoolCareerId(staff, dto.seq())).orElse(null);
				
		if (entity == null) {
			entity = dto.newEntity(staff);
		} else {
			dto.modifyEnity(entity);
		}
		schoolCareerDbPort.save(entity);					
	}

}
