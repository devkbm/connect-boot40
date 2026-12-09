package com.like.cooperation.workcalendar.adapter.in.query.rest;

import static com.like.core.web.util.ResponseEntityUtil.toList;

import java.util.List;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

import com.like.cooperation.workcalendar.adapter.out.query.querydsl.WorkCalendarEventQueryDTO;
import com.like.cooperation.workcalendar.adapter.out.query.querydsl.WorkCalendarEventQueryResultDTO;
import com.like.cooperation.workcalendar.adapter.out.query.querydsl.WorkCalendarEventQuerydsl;
import com.like.core.message.MessageUtil;

@PrimaryAdapter
@RestController
public class WorkCalendarEventQueryController {

	private WorkCalendarEventQuerydsl service;
	
	public WorkCalendarEventQueryController(WorkCalendarEventQuerydsl service) {
		this.service = service;
	}
	
	@GetMapping("/api/grw/workcalendarevent")
	public ResponseEntity<?> getScheduleList(@ModelAttribute WorkCalendarEventQueryDTO searchCondition) {										
		
		List<WorkCalendarEventQueryResultDTO> list = service.getScheduleList(searchCondition);
		
		return toList(list, MessageUtil.getQueryMessage(list.size()));												
	}
}
