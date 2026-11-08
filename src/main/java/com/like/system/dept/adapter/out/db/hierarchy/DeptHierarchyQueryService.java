package com.like.system.dept.adapter.out.db.hierarchy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.like.system.dept.adapter.in.web.hierarchy.DeptHierarchyQueryDTO;
import com.like.system.dept.adapter.in.web.hierarchy.DeptHierarchyQueryResultDTONgZorro;
import com.like.system.dept.domain.DeptHierarchy;
import com.like.system.dept.domain.DeptHierarchyGenerator;

@Transactional(readOnly = true)
@Service
public class DeptHierarchyQueryService {

	DeptHierarchyQuerydsl repository;
			
	public DeptHierarchyQueryService(DeptHierarchyQuerydsl repository) {
		this.repository = repository;
	}		
	
	public List<?> query(DeptHierarchyQueryDTO dto) {
		
		String comanyCode = dto.company() == null ? dto.companyCode() : dto.company();

		DeptHierarchyGenerator generator = new DeptHierarchyGenerator(this.repository.getAllNodes(comanyCode));
		
		List<DeptHierarchy> list = generator.getTreeNodes();		
		
		List<DeptHierarchyQueryResultDTONgZorro> after_list = new ArrayList<>();
		
		copyTreeNodes(list, after_list);
		
		return after_list;		
	}
	
	private void copyTreeNodes(List<DeptHierarchy> original_list, List<DeptHierarchyQueryResultDTONgZorro> copy_list) {
		DeptHierarchyQueryResultDTONgZorro newNode = null;
		
		for (DeptHierarchy node: original_list) {
			newNode = convert(node);
			copyChildren(newNode, node);			
			copy_list.add(newNode);		
		}
	}
	
	private void copyChildren(DeptHierarchyQueryResultDTONgZorro parent, DeptHierarchy orignal) {			
		DeptHierarchyQueryResultDTONgZorro newNode = null;
		
		if (orignal.getChildren() == null) return;
		
		for (DeptHierarchy node: orignal.getChildren()) {
			newNode = convert(node);
			if (parent.getChildren() == null) parent.setChildren(new ArrayList<>());
			
			parent.getChildren().add(newNode);
			copyChildren(newNode, node);
		}
	}
	
	private DeptHierarchyQueryResultDTONgZorro convert(DeptHierarchy dto) {
		return DeptHierarchyQueryResultDTONgZorro.build(dto);
	}	
	
}
