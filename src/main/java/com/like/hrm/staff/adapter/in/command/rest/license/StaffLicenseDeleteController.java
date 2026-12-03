package com.like.hrm.staff.adapter.in.command.rest.license;

import static com.like.core.web.util.ResponseEntityUtil.toOne;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.hrm.staff.application.port.in.staff.license.delete.StaffLicenseDeleteUseCase;

@PrimaryAdapter
@RestController
public class StaffLicenseDeleteController {

	private StaffLicenseDeleteUseCase useCase;
		
	public StaffLicenseDeleteController(StaffLicenseDeleteUseCase useCase) {
		this.useCase = useCase;
	}
	
	@DeleteMapping("/api/hrm/staff/{staffId}/license/{seq}")
	public ResponseEntity<?> deleteFamily(@RequestParam String companyCode
										 ,@PathVariable String staffId
									     ,@PathVariable Long seq) {
						
		useCase.delete(companyCode, staffId, seq);  									
		
		return toOne(null, MessageUtil.getDeleteMessage(1));									
	}
}
