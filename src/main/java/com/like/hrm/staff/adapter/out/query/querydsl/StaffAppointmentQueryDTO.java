package com.like.hrm.staff.adapter.out.query.querydsl;

import java.time.LocalDate;

public record StaffAppointmentQueryDTO(
		String companyCode,
		String staffNo,
		String appointmentTypeCode,
		LocalDate from,
		LocalDate to		
		) {

}
