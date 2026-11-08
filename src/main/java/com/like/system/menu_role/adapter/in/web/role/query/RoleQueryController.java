package com.like.system.menu_role.adapter.in.web.role.query;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.menu_role.adapter.out.db.role.RoleQueryDbAdpater;

@PrimaryAdapter
@RestController
public class RoleQueryController {

	private RoleQueryDbAdpater service;
	
	public RoleQueryController(RoleQueryDbAdpater service) {
		this.service = service;				
	}
	
	@GetMapping("/api/system/role")
	public ResponseEntity<?> getAuthorityList(RoleQueryDTO dto) {				
		
		List<RoleQueryResultDTO> list = service.getRoleList(dto);								 							
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
}
