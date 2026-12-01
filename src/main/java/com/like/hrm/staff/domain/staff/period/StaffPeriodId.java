package com.like.hrm.staff.domain.staff.period;

import java.io.Serializable;
import java.util.Objects;

import com.like.hrm.staff.domain.staff.Staff;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class StaffPeriodId implements Serializable {
	
	private static final long serialVersionUID = 1961973101886772836L;
	
	@Column(name="STAFF_ID")
	String staffId;
	
	@Column(name="PERIOD_TYPE_CD")
	String periodType;
		
	@Column(name="SEQ", comment="등록순번")
	Long seq;
	
	public StaffPeriodId() {} 
	
	public StaffPeriodId(
			Staff staff,
			String periodType,
			Long seq
			) {
		this.staffId = staff.id();this.periodType = periodType;
		this.seq = seq;
	}
	
	/*
	public StaffPeriodId(
			String companyCode,
			String staffNo,
			String periodType,
			Long seq
			) {
		this.companyCode = companyCode;
		this.staffNo = staffNo;
		this.periodType = periodType;
		this.seq = seq;
	}
	*/

	public String staffId() {
		return staffId;
	}

	public String periodType() {
		return periodType;
	}

	public Long seq() {
		return seq;
	}

	@Override
	public int hashCode() {
		return Objects.hash(periodType, seq, staffId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StaffPeriodId other = (StaffPeriodId) obj;
		return Objects.equals(periodType, other.periodType) && Objects.equals(seq, other.seq)
				&& Objects.equals(staffId, other.staffId);
	}

	
	
	
}
