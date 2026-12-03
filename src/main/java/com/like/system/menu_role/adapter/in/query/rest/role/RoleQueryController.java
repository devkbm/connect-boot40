package com.like.system.menu_role.adapter.in.query.rest.role;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.menu_role.adapter.out.query.db.role.RoleQueryDTO;
import com.like.system.menu_role.adapter.out.query.db.role.RoleQuerydsl;
import com.like.system.menu_role.adapter.out.query.db.role.RoleQueryResultDTO;

@PrimaryAdapter
@RestController
public class RoleQueryController {

	private RoleQuerydsl service;
	
	public RoleQueryController(RoleQuerydsl service) {
		this.service = service;				
	}
	
	@GetMapping("/api/system/role")
	public ResponseEntity<?> getAuthorityList(RoleQueryDTO dto) {				
		
		List<RoleQueryResultDTO> list = service.getRoleList(dto);								 							
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
}
