package com.like.hrm.staff.adapter.out.command.db.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import com.like.hrm.staff.domain.staff.Staff;

@Repository
public interface StaffJpaRepository extends JpaRepository<Staff, Long>, QuerydslPredicateExecutor<Staff> {			
}
