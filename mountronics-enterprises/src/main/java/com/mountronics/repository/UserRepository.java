package com.mountronics.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mountronics.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

	Optional<User> findByUsername(String username);
}
