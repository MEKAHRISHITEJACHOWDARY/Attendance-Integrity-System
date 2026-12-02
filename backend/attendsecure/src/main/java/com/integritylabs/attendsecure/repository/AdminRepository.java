package com.integritylabs.attendsecure.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.integritylabs.attendsecure.entity.Admin;


public interface AdminRepository 
        extends JpaRepository<Admin, Long> {


    Optional<Admin> findByEmail(String email);

}