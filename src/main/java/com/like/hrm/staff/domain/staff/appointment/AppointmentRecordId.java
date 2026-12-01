package com.like.hrm.staff.domain.staff.appointment;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.like.hrm.staff.domain.staff.Staff;

@Embeddable
public class AppointmentRecordId implements Serializable {
	
	private static final long serialVersionUID = -9052607243196727987L;

	@Column(name="STAFF_ID")
	String staffId;
		
	@Column(name="SEQ", comment="등록순번")
	Long seq;
	
	public AppointmentRecordId(Staff staff, Long seq) {
		this.staffId = staff.id();
		this.seq = seq;
	}
	
	/*
	public AppointmentRecordId(String companyCode, String staffNo, Long seq) {
		this.companyCode = companyCode;
		this.staffNo = staffNo;
		this.seq = seq;
	}
	*/
	
	public AppointmentRecordId() {}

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
		AppointmentRecordId other = (AppointmentRecordId) obj;
		return Objects.equals(seq, other.seq) && Objects.equals(staffId, other.staffId);
	}

	
	
}
