package com.like.hrm.staff.application.service.staff.family;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.like.hrm.staff.application.port.in.staff.family.save.StaffFamilySaveDTO;
import com.like.hrm.staff.application.port.in.staff.family.save.StaffFamilySaveUseCase;
import com.like.hrm.staff.application.port.out.staff.StaffPort;
import com.like.hrm.staff.application.port.out.staff.StaffFamilyPort;
import com.like.hrm.staff.domain.staff.Staff;
import com.like.hrm.staff.domain.staff.family.StaffFamily;
import com.like.hrm.staff.domain.staff.family.StaffFamilyId;

import jakarta.persistence.EntityNotFoundException;

@Transactional
@Application
@Service
public class StaffFamilySaveService implements StaffFamilySaveUseCase {

	StaffPort staffDbPort;
	StaffFamilyPort familyDbPort;
	
	StaffFamilySaveService(StaffPort staffDbPort, StaffFamilyPort familyDbPort) {
		this.staffDbPort = staffDbPort;
		this.familyDbPort = familyDbPort;
	}
	
	@Override
	public void save(StaffFamilySaveDTO dto) {
		Staff staff = null; /* this.staffDbPort.select(dto.companyCode(), dto.staffNo())
								 	  .orElseThrow(() -> new EntityNotFoundException(dto.staffNo() + " 직원정보가 존재하지 않습니다.")); */
		StaffFamily entity = familyDbPort.select(new StaffFamilyId(staff, dto.seq())).orElse(null);
		
		if (entity == null) {
			entity = dto.newEntity(staff);
		} else {
			dto.modifyEntity(entity);
		}
		this.familyDbPort.save(entity);					
	}

}
