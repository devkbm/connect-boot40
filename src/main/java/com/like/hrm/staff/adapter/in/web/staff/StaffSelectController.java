package com.like.hrm.staff.adapter.in.web.staff;

import static com.like.core.web.util.ResponseEntityUtil.toOne;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.hrm.staff.adapter.out.db.staff.querydsl.StaffQueryQuerydsl;

@PrimaryAdapter
@RestController
public class StaffSelectController {
	
	StaffQueryQuerydsl query;
		
	public StaffSelectController(StaffQueryQuerydsl query) {
		this.query = query;
	}		
	
	@GetMapping("/api/hrm/staff/{id}")
	public ResponseEntity<?> getStaff(@RequestParam String companyCode, @PathVariable Long id) {
								
		StaffSelectDTO dto = query.select(id); 
		
		return toOne(dto, MessageUtil.getQueryMessage(dto == null ? 0 : 1));
	}		
			
}
