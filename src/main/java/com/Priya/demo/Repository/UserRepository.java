package com.Priya.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Priya.demo.Entity.User;

public interface UserRepository extends JpaRepository<User,Integer> {
	User findByUsername(String username);
}
 