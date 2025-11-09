package com.zosh.repository;

import com.zosh.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> { // entity , type

    public User findByEmail(String email);  // in_build method in jpa repo




}
