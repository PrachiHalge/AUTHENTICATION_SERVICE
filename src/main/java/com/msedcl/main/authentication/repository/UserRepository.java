package com.msedcl.main.authentication.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.msedcl.main.authentication.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByUserNameAndPassword(String username, String password);
}
