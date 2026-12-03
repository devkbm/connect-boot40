package com.like.system.menu_role.adapter.in.command.rest.role;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.menu_role.application.port.in.role.delete.RoleDeleteUseCase;

@PrimaryAdapter
@RestController
public class RoleDeleteController {

	RoleDeleteUseCase useCase;
	
	public RoleDeleteController(RoleDeleteUseCase useCase) {
		this.useCase = useCase;
	}
	
	@DeleteMapping("/api/system/role/{roleId}")
	public ResponseEntity<?> deleteAuthority(@RequestParam String companyCode, @PathVariable String roleId) {
		
		useCase.delete(companyCode, roleId);					
			
		return toList(null, MessageUtil.getDeleteMessage(1));
	}
}
