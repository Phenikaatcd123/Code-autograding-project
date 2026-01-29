package com.autograding.auth.repository;

import com.autograding.auth.entity.User;
import org.stringframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

pulbic interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}