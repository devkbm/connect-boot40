package com.like.system.user.application.service.profile;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.system.user.application.port.in.profile.SystemUserProfileSelectDTO;
import com.like.system.user.application.port.in.profile.SystemUserProfileSelectDTOMapper;
import com.like.system.user.application.port.in.profile.SystemUserProfileSelectSessionDTO;
import com.like.system.user.application.port.in.profile.SystemUserProfileSelectUseCase;
import com.like.system.user.application.port.out.SystemUserPort;
import com.like.system.user.domain.SystemUser;

@Application
@Service
public class SystemUserProfileSelectService implements SystemUserProfileSelectUseCase {

	SystemUserPort dbPort;	
	
	SystemUserProfileSelectService(SystemUserPort dbPort) {
		this.dbPort = dbPort;
	}
	
	@Override
	public SystemUserProfileSelectDTO select(String companyCode, String userId, SystemUserProfileSelectSessionDTO dto) {
		
		SystemUser entity = dbPort.select(userId).orElse(null);
								
		return SystemUserProfileSelectDTOMapper.toDTO(entity, dto);
	}

}
