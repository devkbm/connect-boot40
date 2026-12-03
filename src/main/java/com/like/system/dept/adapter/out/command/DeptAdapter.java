package com.like.system.dept.adapter.out.command;

import java.util.Optional;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.dept.adapter.out.command.data.DeptJpaRepository;
import com.like.system.dept.application.port.out.DeptPort;
import com.like.system.dept.domain.Dept;
import com.like.system.dept.domain.DeptId;

@SecondaryAdapter
@Repository
public class DeptAdapter implements DeptPort {

	DeptJpaRepository repository;
	
	public DeptAdapter(DeptJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public boolean exists(String companyCode, String deptCode) {
		return this.repository.existsById(new DeptId(companyCode, deptCode));
	}

	@Override
	public Optional<Dept> select(String companyCode, String deptCode) {		
		return this.repository.findById(new DeptId(companyCode, deptCode));
	}
	
	@Override
	public void save(Dept entity) {
		this.repository.save(entity);		
	}

	@Override
	public void delete(String companyCode, String deptCode) {
		this.repository.deleteById(new DeptId(companyCode, deptCode));		
	}
	
}
