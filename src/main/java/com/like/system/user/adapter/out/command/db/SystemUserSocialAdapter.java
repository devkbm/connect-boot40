package com.like.system.user.adapter.out.command.db;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.user.adapter.out.command.db.data.SystemUserSocialRepository;
import com.like.system.user.application.port.out.SystemUserSocialEmailPort;
import com.like.system.user.domain.oauth2.SystemUserSocialEmail;
import com.like.system.user.domain.oauth2.SystemUserSocialEmailId;

@SecondaryAdapter
@Repository
public class SystemUserSocialAdapter implements SystemUserSocialEmailPort {

	SystemUserSocialRepository repository;
	
	SystemUserSocialAdapter(SystemUserSocialRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public Optional<SystemUserSocialEmail> select(SystemUserSocialEmailId id) {
		return repository.findById(id);
	}

	@Override
	public void save(SystemUserSocialEmail entity) {
		repository.save(entity);
	}

	@Override
	public void delete(SystemUserSocialEmailId id) {
		repository.deleteById(id);
	}

}
