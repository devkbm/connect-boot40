package com.like.cooperation.board.adapter.in.command.rest.post;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.like.cooperation.board.application.port.in.post.save.PostSaveByMultiPartUseCase;
import com.like.cooperation.board.application.port.in.post.save.PostSaveByMultipartDTO;
import com.like.core.message.MessageUtil;

@PrimaryAdapter
@Controller
public class PostSaveByMultiPartController {	
					
	PostSaveByMultiPartUseCase useCase;	
	
	public PostSaveByMultiPartController(PostSaveByMultiPartUseCase useCase) {				
		this.useCase = useCase;
	}	
			
	@PostMapping("/api/grw/board/post_multipart")
	@ResponseBody
	public ResponseEntity<?> saveWithMultiPartFile(PostSaveByMultipartDTO dto) throws Exception {													
											
		useCase.save(dto);											
		
		return toList(null, MessageUtil.getSaveMessage(1));
	}		
	
}
