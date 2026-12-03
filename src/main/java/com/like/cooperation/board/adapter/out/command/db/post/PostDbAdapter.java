package com.like.cooperation.board.adapter.out.command.db.post;

import java.util.List;
import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.cooperation.board.adapter.out.command.db.board.data.BoardRepository;
import com.like.cooperation.board.adapter.out.command.db.post.data.PostRepository;
import com.like.cooperation.board.application.port.out.post.PostCommandDbPort;
import com.like.cooperation.board.domain.post.Post;

@SecondaryAdapter
@Repository
public class PostDbAdapter implements PostCommandDbPort {
	PostRepository repository;
	BoardRepository boardRepository;	
	
	PostDbAdapter(PostRepository repository, BoardRepository boardRepository) {
		this.repository = repository;
		this.boardRepository = boardRepository;		
	}

	@Override
	public Optional<Post> select(Long id) {
		return this.repository.findById(id);
	}

	@Override
	public void save(Post entity) {
		this.repository.save(entity);
	}
	
	@Override
	public void save(List<Post> entities) {
		this.repository.saveAll(entities);
	}
	
	@Override
	public void delete(Long id) {
		this.repository.deleteById(id);
		
	}

		
	
}
