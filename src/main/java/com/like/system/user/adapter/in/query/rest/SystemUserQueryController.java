package com.like.system.user.adapter.in.query.rest;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.system.user.adapter.out.query.mybatis.SystemUserMapper;
import com.like.system.user.adapter.out.query.mybatis.SystemUserQueryDTO;
import com.like.system.user.adapter.out.query.mybatis.SystemUserQueryResultDTO;

@PrimaryAdapter
@RestController
public class SystemUserQueryController {
	
	SystemUserMapper query;
	
	public SystemUserQueryController(SystemUserMapper query) {
		this.query = query;
	}
			
	@GetMapping("/api/system/user")
	public ResponseEntity<?> getUserList(SystemUserQueryDTO dto) {
												
		List<SystemUserQueryResultDTO> dtoList = query.selectList(dto);			
		
		return toList(dtoList, MessageUtil.getQueryMessage(dtoList.size()));
	}
}
