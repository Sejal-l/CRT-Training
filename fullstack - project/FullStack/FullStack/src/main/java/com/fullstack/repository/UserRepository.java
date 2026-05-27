package com.fullstack.repository;
import com.fullstack.repository.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack.User;

public interface UserRepository extends JpaRepository<User,Long> {

}
