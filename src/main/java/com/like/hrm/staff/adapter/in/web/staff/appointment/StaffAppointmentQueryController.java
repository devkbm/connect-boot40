package com.like.hrm.staff.adapter.in.web.staff.appointment;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.like.core.message.MessageUtil;
import com.like.hrm.staff.adapter.in.web.staff.StaffAppointmentQueryDTO;
import com.like.hrm.staff.adapter.in.web.staff.StaffAppointmentQueryResultDTO;
import com.like.hrm.staff.adapter.out.db.staff.querydsl.StaffAppointmentQuerydsl;

@PrimaryAdapter
@RestController
public class StaffAppointmentQueryController {

	StaffAppointmentQuerydsl query;
	
	public StaffAppointmentQueryController(StaffAppointmentQuerydsl useCase) {
		this.query = useCase;
	}
	
	@GetMapping("/api/hrm/staff/{staffId}/record")
	public ResponseEntity<?> getStaffAppointmentRecordList(@RequestParam String companyCode, @PathVariable String staffId) {
										
		List<StaffAppointmentQueryResultDTO> list = query.select(companyCode, staffId); 		
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
	
	@GetMapping("/api/hrm/staff/record")
	public ResponseEntity<?> getAllAppointmentRecordList(StaffAppointmentQueryDTO dto) {
										
		List<StaffAppointmentQueryResultDTO> list = query.query(dto); 		
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));
	}
}
