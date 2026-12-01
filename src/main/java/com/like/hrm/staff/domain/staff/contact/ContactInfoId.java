package com.like.hrm.staff.domain.staff.contact;

import java.util.Objects;

import com.like.hrm.staff.domain.staff.Staff;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ContactInfoId {

	@Column(name="STAFF_ID")
	String staffId;
			
	@Column(name="CONTACT_TYPE", comment="유형")
	String type;	
	
	public ContactInfoId(Staff staff, String type) {
		this.staffId = staff.id();
		this.type = type;
	}
	
	public ContactInfoId() {}

	public String staffId() {
		return staffId;
	}

	public String type() {
		return type;
	}

	@Override
	public int hashCode() {
		return Objects.hash(staffId, type);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContactInfoId other = (ContactInfoId) obj;
		return Objects.equals(staffId, other.staffId) && Objects.equals(type, other.type);
	}

		
	
}
