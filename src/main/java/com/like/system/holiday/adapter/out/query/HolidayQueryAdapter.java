package com.like.system.holiday.adapter.out.query;

import java.time.LocalDate;
import java.util.List;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.springframework.stereotype.Repository;

import com.like.system.holiday.adapter.out.command.db.data.HolidayJpaRepository;
import com.like.system.holiday.application.port.out.HolidayQueryPort;
import com.like.system.holiday.domain.Holiday;
import com.like.system.holiday.domain.QHoliday;
import com.querydsl.core.types.Predicate;

@SecondaryAdapter
@Repository
public class HolidayQueryAdapter implements HolidayQueryPort {

	HolidayJpaRepository repository;
	
	HolidayQueryAdapter(HolidayJpaRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public List<Holiday> selectList(String companyCode, LocalDate fromDate, LocalDate toDate) {
		QHoliday qHoliday = QHoliday.holiday;
		Predicate predicate = qHoliday.id.companyCode.eq(companyCode)
						 .and(qHoliday.id.date.goe(fromDate).and(qHoliday.id.date.loe(toDate)));
				
		return this.repository.findAll(predicate);
	}

}
