package com.bizFlow.common.modules.user.repository;

import com.bizFlow.common.modules.user.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
//Role – අපේ Entity class එක.
//Long – Primary Key එකේ data type එක.
    Optional<Role> findByName(String name);
}