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

import io.hypersistence.utils.hibernate.id.Tsid;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p> 직원정보 </p>
 *  - 입사, 퇴사시 마다 SEQ 증가
 *  - 다른 기관으로 파견시 처리는?? 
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
	@Tsid
	@Column(name="STAFF_ID")
	Long id;
	
	@Column(name="STAFF_NO")
	String staffNo;
	
	@Column(name="SEQ")
	Long seq;
	
	@Column(name="ORG_CD")
	String companyCode;
												
	@Column(name="JOIN_COMP_DT", comment="입사일")
	LocalDate joinDate;
		
	@Column(name="RETIRE_COMP_DT", comment="퇴사일")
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
			Long seq
			) {
		this.person 		= person;
		this.companyCode	= companyCode;
		this.staffNo 		= strategy.create();
		this.seq			= seq;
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
