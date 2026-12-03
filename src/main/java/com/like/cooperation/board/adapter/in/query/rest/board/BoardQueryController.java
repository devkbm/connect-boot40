package com.like.cooperation.board.adapter.in.query.rest.board;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.like.common.dto.HtmlSelectOptionRecord;
import com.like.common.dto.HtmlSelectOptionable;
import com.like.cooperation.board.adapter.out.query.querydsl.BoardListQuerydsl;
import com.like.cooperation.board.adapter.out.query.querydsl.BoardQueryDTO;
import com.like.cooperation.board.adapter.out.query.querydsl.BoardQueryResultDTO;
import com.like.cooperation.board.adapter.out.query.querydsl.BoardTreeQuerydsl;
import com.like.core.message.MessageUtil;

@PrimaryAdapter
@RestController
public class BoardQueryController {
	
	BoardListQuerydsl list;
	BoardTreeQuerydsl tree;
	
	public BoardQueryController(
			BoardListQuerydsl list,
			BoardTreeQuerydsl tree
			) {		
		this.list = list;
		this.tree = tree;
	}
	
	@GetMapping("/api/grw/board/boardType")
	public ResponseEntity<?> getMenuTypeList() {				
		
		List<HtmlSelectOptionRecord> list = HtmlSelectOptionable.fromEnum(BoardTypeDTO.class);			
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
	
	@GetMapping("/api/grw/boardHierarchy")
	public ResponseEntity<?> getBoardHierarchyList() {
											
		List<?> list = tree.selectHierarchy();				 			
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}	
	
	@GetMapping("/api/grw/board")
	public ResponseEntity<?> getBoardList(BoardQueryDTO dto) {
		List<BoardQueryResultDTO> dtoList = list.selectList(dto); 												
				
		return toList(dtoList, MessageUtil.getQueryMessage(dtoList.size()));
	}	
	

}
