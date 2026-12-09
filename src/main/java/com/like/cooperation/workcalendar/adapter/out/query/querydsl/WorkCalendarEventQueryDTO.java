package com.like.cooperation.workcalendar.adapter.out.query.querydsl;

import org.jspecify.annotations.Nullable;

public record WorkCalendarEventQueryDTO(		
		String fkWorkCalendar,		
		String fromDate,		
		String toDate,
		@Nullable String title
		) {
		
}