package com.BasicSecuritySpring.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.BasicSecuritySpring.app.entity.User;


public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByCedula(String cedula);

}
