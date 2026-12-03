package com.like.system.menu_role.adapter.in.query.rest.menu;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.menu_role.adapter.out.query.db.menu.MenuGroupQueryDTO;
import com.like.system.menu_role.adapter.out.query.db.menu.MenuGroupQuerydsl;
import com.like.system.menu_role.adapter.out.query.db.menu.MenuGroupQueryResultDTO;

@PrimaryAdapter
@RestController
public class MenuGroupQueryController {

	MenuGroupQuerydsl useCase;
	
	MenuGroupQueryController(MenuGroupQuerydsl useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/system/menugroup")
	public ResponseEntity<?> getMenuGroupList(MenuGroupQueryDTO dto) {				
		
		List<MenuGroupQueryResultDTO> dtoList = useCase.selectList(dto); 																								 
		
		return toList(dtoList, MessageUtil.getQueryMessage(dtoList.size()));
	}
}
