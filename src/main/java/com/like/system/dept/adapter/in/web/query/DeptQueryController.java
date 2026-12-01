package com.like.system.dept.adapter.in.web.query;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

import com.like.system.dept.adapter.out.db.query.DeptQueryDTO;
import com.like.system.dept.adapter.out.db.query.DeptQueryResultDTO;
import com.like.system.dept.adapter.out.db.query.DeptQuerydsl;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@PrimaryAdapter
@RestController
public class DeptQueryController {

	DeptQuerydsl useCase;
	
	DeptQueryController(DeptQuerydsl useCase) {
		this.useCase = useCase;
	}
	
	@GetMapping("/api/system/dept")
	public ResponseEntity<?> getDeptList(@ModelAttribute DeptQueryDTO dto) {
							
		log.info(dto.toString());
		
		List<DeptQueryResultDTO> list = useCase.select(dto);  						 						
		
		return toList(list, String.format("%d 건 조회되었습니다.", list.size()));
	}
}
