package com.like.system.webresource.application.service;

import org.jmolecules.architecture.hexagonal.Application;
import org.springframework.stereotype.Service;

import com.like.system.webresource.application.port.in.delete.WebResourceDeleteUseCase;
import com.like.system.webresource.application.port.out.WebResourcePort;

@Application
@Service
public class WebResourceDeleteService implements WebResourceDeleteUseCase {

	WebResourcePort port;
	
	WebResourceDeleteService(WebResourcePort port) {
		this.port = port;
	}
	
	@Override
	public void delete(String webResourceId) {
		this.port.delete(webResourceId);		
	}
	
}
