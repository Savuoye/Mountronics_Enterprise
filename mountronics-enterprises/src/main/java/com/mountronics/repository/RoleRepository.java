package com.mountronics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mountronics.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{

	Role findByRoleName(String roleName);
}
