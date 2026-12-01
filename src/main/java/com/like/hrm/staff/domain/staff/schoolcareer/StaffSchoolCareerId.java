package com.like.hrm.staff.domain.staff.schoolcareer;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.like.hrm.staff.domain.staff.Staff;

@Embeddable
public class StaffSchoolCareerId implements Serializable {
		
	private static final long serialVersionUID = -752236787842572663L;
	
	@Column(name="STAFF_ID")
	String staffId;
			
	@Column(name="SEQ", comment="등록순번")
	Long seq;
	
	public StaffSchoolCareerId(Staff staff, Long seq) {
		this.staffId = staff.id();		
		this.seq = seq;
	}
	
	/*
	public StaffSchoolCareerId(String companyCode, String staffNo, Long seq) {
		this.companyCode = companyCode;
		this.staffNo = staffNo;
		this.seq = seq;
	}
	*/
	
	protected StaffSchoolCareerId() {}

	public String staffId() {
		return staffId;
	}
	
	public Long seq() {
		return seq;
	}

	@Override
	public int hashCode() {
		return Objects.hash(seq, staffId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StaffSchoolCareerId other = (StaffSchoolCareerId) obj;
		return Objects.equals(seq, other.seq) && Objects.equals(staffId, other.staffId);
	}	
	
}
