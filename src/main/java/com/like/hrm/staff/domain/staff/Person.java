package com.like.hrm.staff.domain.staff;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.like.core.jpa.domain.AbstractAuditEntity;

import io.hypersistence.utils.hibernate.id.Tsid;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 직원 개인정보
 *  - 주민번호 기준 1개 엔티티
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Table(name = "HRMPERSON")
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Person extends AbstractAuditEntity {

	@Id
	@Tsid
	@Column(name="PERSON_ID")
	Long id;
	
	@Embedded
	StaffName name;
	
	@Embedded
	ResidentRegistrationNumber rrn;
	
	@Column(name="GENDER", comment="성별")
	String gender;
					
	@Column(name="BIRTHDAY", comment="생일")
	LocalDate birthday;
	
	public Person(
			StaffName name,
			String rrn,			
			LocalDate birthday
			) {
		
		this.name = name;
		this.rrn = ResidentRegistrationNumber.of(rrn);
		this.gender = this.rrn.getGender();
		this.birthday = birthday;
	}
		
}
