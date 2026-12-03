package com.like.system.user.adapter.out.command.db;

import java.util.ArrayList;
import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.menu_role.adapter.out.command.db.role.data.RoleJpaRepository;
import com.like.system.menu_role.adapter.out.command.db.role.entity.RoleJpaEntity;
import com.like.system.menu_role.adapter.out.command.db.role.entity.RoleJpaEntityId;
import com.like.system.user.adapter.out.command.db.data.SystemUserRoleRepository;
import com.like.system.user.application.port.out.SystemUserRolePort;
import com.like.system.user.domain.SystemUserCompanyRole;

@SecondaryAdapter
@Repository
public class SystemUserRoleAdapter implements SystemUserRolePort {

	SystemUserRoleRepository repository;
	RoleJpaRepository roleRepository;
	
	SystemUserRoleAdapter(SystemUserRoleRepository repository,
							  RoleJpaRepository roleRepository) {
		this.repository = repository;
		this.roleRepository = roleRepository;
	}
	
	@Override
	public List<RoleJpaEntity> select(String companyCode, List<String> roles) {
		if (roles == null) return new ArrayList<>();
		
		return roleRepository.findAllById(roles.stream()
				   			 				   .map(r -> new RoleJpaEntityId(companyCode, r))
				   			 				   .toList());
	}

	@Override
	public void save(List<SystemUserCompanyRole> roleList) {
		repository.saveAll(roleList);
	}

	@Override
	public void delete(List<SystemUserCompanyRole> roleList) {
		repository.deleteAll(roleList);		
	}
	
}
