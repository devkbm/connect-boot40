package com.like.system.menu_role.adapter.out.command.db.role.data;

import org.springframework.data.jpa.repository.JpaRepository;

import com.like.system.menu_role.adapter.out.command.db.role.entity.RoleJpaEntity;
import com.like.system.menu_role.adapter.out.command.db.role.entity.RoleJpaEntityId;

public interface RoleJpaRepository extends JpaRepository<RoleJpaEntity, RoleJpaEntityId> {

}
