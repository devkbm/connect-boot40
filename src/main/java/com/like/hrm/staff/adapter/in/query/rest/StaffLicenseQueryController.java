package com.like.hrm.staff.adapter.in.query.rest;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.hrm.staff.adapter.out.query.querydsl.StaffLicenseQueryResultDTO;
import com.like.hrm.staff.adapter.out.query.querydsl.StaffLicenseQuerydsl;

@PrimaryAdapter
@RestController
public class StaffLicenseQueryController {

	StaffLicenseQuerydsl useCase;
	
	StaffLicenseQueryController(StaffLicenseQuerydsl useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/hrm/staff/{staffId}/license")
	public ResponseEntity<?> getLicense(@RequestParam String companyCode, @PathVariable String staffId) {
						
		List<StaffLicenseQueryResultDTO> list = useCase.select(companyCode, staffId);
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
}
