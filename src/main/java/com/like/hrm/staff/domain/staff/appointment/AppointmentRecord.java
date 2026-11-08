package com.like.hrm.staff.domain.staff.appointment;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.like.core.jpa.domain.AbstractAuditEntity;
import com.like.hrm.staff.domain.staff.Staff;

import io.hypersistence.utils.hibernate.id.Tsid;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

@JsonIgnoreProperties(ignoreUnknown = true, value = {"staff"})
@ToString(exclude = {"staff"})
@EqualsAndHashCode(callSuper = false, of = {"id"})
@Accessors(fluent = true) @Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "HRMSTAFFAPPOINTMENTRECORD")
@EntityListeners(AuditingEntityListener.class)
public class AppointmentRecord extends AbstractAuditEntity implements Serializable {

	private static final long serialVersionUID = 3842729148497015523L;

	@ManyToOne(fetch = FetchType.LAZY)
	/*@JoinColumns({
		@JoinColumn(name = "ORG_CD", nullable=false, insertable=false, updatable=false),
		@JoinColumn(name = "STAFF_NO", nullable=false, insertable=false, updatable=false)
	})*/
	@JoinColumn(name = "STAFF_ID", nullable=false, insertable=false, updatable=false)
	
	private Staff staff;
	
	//@EmbeddedId
	//AppointmentRecordId id;
	
	@Id
	@Tsid
	@Column(name="APPOINT_ID")
	Long id;
			
	@Column(name="APPOINTMENT_TYPE_CODE", comment="발령분류코드")
	String appointmentTypeCode;
		
	@Column(name="APPOINTMENT_DT", comment="발령일자")
	LocalDate appointmentDate;
	
	@Column(name="APPOINTMENT_END_DT", comment="발령종료일자")
	LocalDate appointmentEndDate;
		
	@Column(name="RECORD_NAME", comment="발령명")
	String recordName;
	
	@Column(name="CMT", comment="비고")
	String comment;
			
	@Enumerated(EnumType.STRING)
	@Column(name="APPLY_TYPE_CD")	
	AppointmentApplyType applyType;
		
	@Column(name="COMPLETE_YN", comment="완료여부")
	Boolean isCompleted;			
	
	@Embedded
	AppointmentInformation info;
	
	@Builder
	public AppointmentRecord(
			Staff staff,
			String appointmentTypeCode,
			AppointmentApplyType applyType,
			LocalDate appointmentDate,
			LocalDate appointmentEndDate,
			String recordName,
			String comment,
			AppointmentInformation info
			) {
		this.staff = staff;
		//this.id = new AppointmentRecordId(staff, staff.appointmentRecordList().nextSequence());
		this.appointmentTypeCode = appointmentTypeCode;
		this.applyType = applyType;
		this.appointmentDate = appointmentDate;
		this.appointmentEndDate = appointmentEndDate;
		this.recordName = recordName;
		this.comment = comment;
		this.info = info;
		
		this.isCompleted = false;
	}
			
	@Builder(builderMethodName = "modifyBuilder", buildMethodName = "modify")
	public void modify(
			AppointmentApplyType applyType,
			LocalDate appointmentDate,
			LocalDate appointmentEndDate,
			String recordName,
			String comment,
			AppointmentInformation info
			) {
		
		if (isCompleted == true) {
			throw new IllegalStateException("처리 완료된 발령은 수정할수 없습니다.");
		}
		
		this.applyType = applyType;
		this.appointmentDate = appointmentDate;
		this.appointmentEndDate = appointmentEndDate;
		this.recordName = recordName;
		this.info = info;
	}
	
	public void complete( ) {
		this.isCompleted = true;
	}
}
