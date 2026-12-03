package com.like.cooperation.board.adapter.in.command.rest.post;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.like.cooperation.board.application.port.in.post.delete.PostDeleteUseCase;
import com.like.cooperation.board.util.Base64Util;
import com.like.core.message.MessageUtil;

@PrimaryAdapter
@Controller
public class PostDeleteController {	
			
	PostDeleteUseCase useCase;	
		
	public PostDeleteController(PostDeleteUseCase useCase) {		
		this.useCase = useCase;		
	}	
		
	@DeleteMapping("/api/grw/board/post/{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
		useCase.delete(Base64Util.fromBase64Decode(id));							
		
		return toList(null, MessageUtil.getDeleteMessage(1));
	}			
		
	
}
