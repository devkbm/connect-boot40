package com.like.hrm.staff.domain.staff;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.like.core.jpa.domain.AbstractAuditEntity;
import com.like.hrm.staff.domain.staff.appointment.AppointmentRecordList;
import com.like.hrm.staff.domain.staff.contact.ContactInfoList;
import com.like.hrm.staff.domain.staff.dutyresponsibility.StaffDutyList;
import com.like.hrm.staff.domain.staff.family.StaffFamilyList;
import com.like.hrm.staff.domain.staff.license.StaffLicenseList;
import com.like.hrm.staff.domain.staff.period.StaffPeriod;
import com.like.hrm.staff.domain.staff.period.StaffPeriodList;
import com.like.hrm.staff.domain.staff.schoolcareer.StaffSchoolCareerList;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p> 직원정보 </p>
 *  - 재입사시 
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Accessors(fluent = true) @Getter
@Entity
@SQLRestriction("STAFF_YN = true")
@Table(name = "HRMSTAFF")
@EntityListeners(AuditingEntityListener.class)
public class Staff extends AbstractAuditEntity implements Serializable {

	private static final long serialVersionUID = -3164713918774455925L;
	
	@ManyToOne(fetch = FetchType.LAZY)	
	@JoinColumn(name = "PERSON_ID", nullable=false, insertable=false, updatable=false)
	Person person;
	
	@Id	
	@Column(name="STAFF_ID")
	String id;
			
	@Column(name="ORG_CD")
	String companyCode;
	
	@Column(name="STAFF_NO")
	String staffNo;
	
	@Column(name="STAFF_NAME", comment="직원명")
	String name;	
												
	@Column(name="JOIN_DT", comment="입사일")
	LocalDate joinDate;
		
	@Column(name="RETIRE_DT", comment="퇴사일")
	LocalDate retireDate;
	
	@Column(name="STAFF_YN") 
	Boolean isStaff = true;
			
	@Column(name="IMG_PATH", comment="이미지경로")
	String imagePath;
				
	@Embedded
	AppointmentRecordList appointmentRecordList = new AppointmentRecordList();
		
	@Embedded
	StaffDutyList staffDutyResponsibilityList = new StaffDutyList();
	
	@Embedded
	StaffFamilyList familyList = new StaffFamilyList();
		
	@Embedded
	StaffSchoolCareerList schoolCareerList = new StaffSchoolCareerList();
	
	/**
	 * 자격면허 명단
	 */
	@Embedded
	StaffLicenseList licenseList = new StaffLicenseList();
	
	@Embedded
	StaffPeriodList periodList = new StaffPeriodList();
	
	@Embedded
	ContactInfoList contactInfoList = new ContactInfoList();			
	
	public Staff(
			Person person,
			String companyCode, 
			StaffNoCreateStrategy strategy,
			String name
			) {
		this.person 		= person;
		this.id				= companyCode + strategy.create(); 
		this.companyCode	= companyCode;
		this.staffNo 		= strategy.create();
		this.name			= name;
	}	
									
	public void changeImagePath(String imagePath) {
		this.imagePath = imagePath;
	}	
	
	public StaffPeriod joinCompany(LocalDate joinDate) {
		this.joinDate = joinDate;			
		this.retireDate = LocalDate.of(9999, 12, 31);
		
		if (this.periodList == null) {
			this.periodList = new StaffPeriodList();
		}
						
		StaffPeriod period = new StaffPeriod(
				this,
				"A",
				joinDate,
				LocalDate.of(9999, 12, 31),
				""
				); 
		
		this.periodList.add(period);
		
		return period;
	}
	
	public StaffPeriod retireCompany(LocalDate retireDate) {
		this.retireDate = retireDate;
		
		StaffPeriod period = this.periodList.getMax(this, "A");
		
		period.modify(period.period().from(), retireDate, "");
		
		return period;
	}	
		
}
