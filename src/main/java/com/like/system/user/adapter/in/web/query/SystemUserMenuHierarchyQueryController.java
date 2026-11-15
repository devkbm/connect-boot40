package com.like.system.user.adapter.in.web.query;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.menu_role.export.MenuHierarchyNgZorroDTO;
import com.like.system.user.adapter.out.query.SystemUserMenuHierarchyQueryService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@PrimaryAdapter
@RestController
public class SystemUserMenuHierarchyQueryController {

	SystemUserMenuHierarchyQueryService useCase;
	
	SystemUserMenuHierarchyQueryController(SystemUserMenuHierarchyQueryService useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/system/menuhierarchy/{userId}/{menuGroupCode}")
	public ResponseEntity<?> getMenuGroupHierachy(@RequestParam String companyCode, @PathVariable String userId, @PathVariable String menuGroupCode) {				
		
		log.info("companyCode : "+ companyCode);
		log.info("menuGroupCode : "+ menuGroupCode);
		List<MenuHierarchyNgZorroDTO> menuGroup = useCase.select(companyCode, userId, menuGroupCode); 										
		
		return toList(menuGroup, MessageUtil.getQueryMessage(menuGroup.size()));
	}
}
