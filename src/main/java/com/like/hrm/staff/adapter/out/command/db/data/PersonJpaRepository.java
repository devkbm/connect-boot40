package com.like.hrm.staff.adapter.out.command.db.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import com.like.hrm.staff.domain.staff.Person;

public interface PersonJpaRepository extends JpaRepository<Person, Long>, QuerydslPredicateExecutor<Person> {

}
